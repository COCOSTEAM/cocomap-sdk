package com.cocomap.map;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;

/** HTTP 发送抽象，便于单测注入（始终返回字节）。 */
@FunctionalInterface
interface CocomapTransport {
  HttpResponse<byte[]> send(HttpRequest request) throws IOException, InterruptedException;
}

/** 可可地图 Open API Java 客户端 v2（厂命名空间；Java 11+）。 */
public final class CocomapClient {
  public static final String DEFAULT_BASE_URL = "https://map.culture09.xyz";
  public static final String SDK_VERSION = "2.0.0";
  public static final String PROVIDER_HEADER = "X-Cocomap-Provider";

  private final String apiKey;
  private final String baseUrl;
  private final Duration timeout;
  private final CocomapTransport transport;
  private final AmapClient amap;
  private final TencentClient tencent;
  private final BaiduClient baidu;

  private CocomapClient(Builder builder) {
    this.apiKey = Objects.requireNonNull(builder.apiKey, "apiKey is required");
    this.baseUrl =
        stripTrailingSlash(
            builder.baseUrl != null ? builder.baseUrl : env("COCOMAP_BASE_URL", DEFAULT_BASE_URL));
    this.timeout = builder.timeout != null ? builder.timeout : Duration.ofSeconds(20);
    if (builder.transport != null) {
      this.transport = builder.transport;
    } else {
      HttpClient httpClient = HttpClient.newBuilder().connectTimeout(this.timeout).build();
      this.transport =
          request -> httpClient.send(request, HttpResponse.BodyHandlers.ofByteArray());
    }
    this.amap = new AmapClient(this);
    this.tencent = new TencentClient(this);
    this.baidu = new BaiduClient(this);
  }

  public static Builder builder() {
    return new Builder();
  }

  public AmapClient getAmap() {
    return amap;
  }

  public TencentClient getTencent() {
    return tencent;
  }

  public BaiduClient getBaidu() {
    return baidu;
  }

  CocomapResponse requestJson(
      String method, String path, Map<String, ?> params, String postBodyParam, String provider)
      throws CocomapException {
    Objects.requireNonNull(path, "path is required");
    Objects.requireNonNull(provider, "provider is required");
    Map<String, ?> all = params == null ? Map.of() : params;
    HttpResponse<byte[]> response = send(method, path, all, postBodyParam, provider);
    int status = response.statusCode();
    String text =
        new String(response.body() == null ? new byte[0] : response.body(), StandardCharsets.UTF_8);
    Map<String, Object> payload = JsonLite.parseObject(text);

    if (status < 200 || status >= 300) {
      throw new CocomapHttpException(
          stringOr(payload.get("message"), "HTTP " + status),
          stringOr(payload.get("error"), null),
          castMap(payload.get("meta")),
          status);
    }
    if (!Boolean.TRUE.equals(payload.get("ok"))) {
      throw new CocomapApiException(
          stringOr(payload.get("message"), "API 调用失败"),
          stringOr(payload.get("error"), null),
          castMap(payload.get("meta")),
          status);
    }
    return new CocomapResponse(payload);
  }

  CocomapBinaryResponse requestBinary(String path, Map<String, ?> params, String provider)
      throws CocomapException {
    Objects.requireNonNull(path, "path is required");
    Map<String, ?> query = params == null ? Map.of() : params;
    HttpResponse<byte[]> response = send("GET", path, query, null, provider);
    int status = response.statusCode();
    byte[] body = response.body() == null ? new byte[0] : response.body();

    if (status < 200 || status >= 300) {
      Map<String, Object> payload = JsonLite.parseObject(new String(body, StandardCharsets.UTF_8));
      throw new CocomapHttpException(
          stringOr(payload.get("message"), "HTTP " + status),
          stringOr(payload.get("error"), null),
          castMap(payload.get("meta")),
          status);
    }
    if (!"1".equals(response.headers().firstValue("X-Cocomap-Ok").orElse(""))) {
      throw new CocomapApiException("网关未标记 binary 成功（缺少 X-Cocomap-Ok）", null, Map.of(), status);
    }
    String contentType =
        response
            .headers()
            .firstValue("Content-Type")
            .orElse("")
            .split(";")[0]
            .trim()
            .toLowerCase();
    if (!contentType.startsWith("image/")) {
      throw new CocomapApiException("binary 成功响应缺少 image/* Content-Type", null, Map.of(), status);
    }
    if (body.length == 0) {
      throw new CocomapApiException("binary 成功但无字节流", null, Map.of(), status);
    }
    return new CocomapBinaryResponse(contentType, body);
  }

  private HttpResponse<byte[]> send(
      String method, String path, Map<String, ?> params, String postBodyParam, String provider)
      throws CocomapException {
    Map<String, Object> query = new LinkedHashMap<>();
    String bodyText = null;
    for (Map.Entry<String, ?> entry : params.entrySet()) {
      if (postBodyParam != null && postBodyParam.equals(entry.getKey())) {
        continue;
      }
      Object value = entry.getValue();
      if (value == null) continue;
      String text = String.valueOf(value);
      if (text.isEmpty()) continue;
      query.put(entry.getKey(), text);
    }
    if ("POST".equals(method)) {
      Object raw = params.get(postBodyParam);
      bodyText = serializePostBody(raw, postBodyParam);
    }

    String url = baseUrl + path + buildQuery(query);
    HttpRequest.Builder builder =
        HttpRequest.newBuilder()
            .uri(URI.create(url))
            .timeout(timeout)
            .header("Authorization", "Bearer " + apiKey)
            .header("Accept", "application/json")
            .header("User-Agent", "cocomap-java/" + SDK_VERSION + " provider/" + provider)
            .header(PROVIDER_HEADER, provider);

    if ("POST".equals(method)) {
      builder.header("Content-Type", "application/json;charset=UTF-8");
      builder.POST(HttpRequest.BodyPublishers.ofString(bodyText, StandardCharsets.UTF_8));
    } else {
      builder.GET();
    }

    try {
      return transport.send(builder.build());
    } catch (IOException | InterruptedException e) {
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
      throw new CocomapHttpException(e.getMessage(), null, Map.of(), null);
    }
  }

  private static String serializePostBody(Object raw, String paramName) {
    if (raw == null || String.valueOf(raw).isBlank()) {
      throw new IllegalArgumentException("POST body 参数 " + paramName + " 缺失");
    }
    if (raw instanceof String) {
      String trimmed = ((String) raw).trim();
      JsonLite.assertValidJson(trimmed);
      return trimmed;
    }
    return JsonLite.stringify(raw);
  }

  public static final class Builder {
    private String apiKey = env("COCOMAP_API_KEY", null);
    private String baseUrl;
    private Duration timeout;
    private CocomapTransport transport;

    public Builder apiKey(String apiKey) {
      this.apiKey = apiKey;
      return this;
    }

    public Builder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    public Builder timeout(Duration timeout) {
      this.timeout = timeout;
      return this;
    }

    /** 测试或自定义 HTTP 栈时注入。 */
    Builder transport(CocomapTransport transport) {
      this.transport = transport;
      return this;
    }

    public CocomapClient build() {
      if (apiKey == null || apiKey.isBlank()) {
        throw new IllegalArgumentException("请提供 apiKey 或设置环境变量 COCOMAP_API_KEY");
      }
      return new CocomapClient(this);
    }
  }

  private static String buildQuery(Map<String, ?> params) {
    StringJoiner joiner = new StringJoiner("&", "?", "");
    for (Map.Entry<String, ?> entry : params.entrySet()) {
      Object value = entry.getValue();
      if (value == null) continue;
      String text = String.valueOf(value);
      if (text.isEmpty()) continue;
      joiner.add(
          URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8)
              + "="
              + URLEncoder.encode(text, StandardCharsets.UTF_8));
    }
    String built = joiner.toString();
    return "?".equals(built) ? "" : built;
  }

  private static String stripTrailingSlash(String url) {
    if (url.endsWith("/")) return url.substring(0, url.length() - 1);
    return url;
  }

  private static String env(String key, String fallback) {
    String value = System.getenv(key);
    return value == null || value.isBlank() ? fallback : value;
  }

  private static String stringOr(Object value, String fallback) {
    return value == null ? fallback : String.valueOf(value);
  }

  @SuppressWarnings("unchecked")
  private static Map<String, Object> castMap(Object value) {
    if (value instanceof Map) {
      Map<?, ?> map = (Map<?, ?>) value;
      Map<String, Object> out = new LinkedHashMap<>();
      for (Map.Entry<?, ?> entry : map.entrySet()) {
        out.put(String.valueOf(entry.getKey()), entry.getValue());
      }
      return out;
    }
    return Map.of();
  }
}
