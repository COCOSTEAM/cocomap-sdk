package com.cocomap.map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class CocomapClientTest {
  @Test
  void amapGetSuccess() {
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request -> {
                  assertEquals("amap", request.headers().firstValue(CocomapClient.PROVIDER_HEADER).orElse(""));
                  return fakeResponse(
                      request, 200, "{\"ok\":true,\"data\":{\"status\":\"1\"}}".getBytes(StandardCharsets.UTF_8));
                })
            .build();

    CocomapResponse response = client.getAmap().get("/v3/place/text", Map.of("keywords", "公园"));
    assertTrue(response.isOk());
    assertEquals("1", response.getData().get("status"));
  }

  @Test
  void amapPostSuccess() {
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request -> {
                  assertEquals("POST", request.method());
                  assertTrue(request.headers().firstValue("Content-Type").orElse("").contains("json"));
                  return fakeResponse(
                      request, 200, "{\"ok\":true,\"data\":{\"errcode\":0}}".getBytes(StandardCharsets.UTF_8));
                })
            .build();

    CocomapResponse response =
        client
            .getAmap()
            .post("/v4/grasproad/driving", Map.of("points", "[{\"x\":1,\"y\":2}]"), "points");
    assertTrue(response.isOk());
  }

  @Test
  void amapGetBinarySuccess() {
    byte[] png = new byte[] {(byte) 0x89, 0x50, 0x4e, 0x47};
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request ->
                    fakeResponse(
                        request,
                        200,
                        png,
                        Map.of(
                            "Content-Type", List.of("image/png"),
                            "X-Cocomap-Ok", List.of("1"))))
            .build();

    CocomapBinaryResponse response =
        client.getAmap().getBinary("/v3/staticmap", Map.of("location", "1,2"));
    assertTrue(response.isOk());
    assertEquals("image/png", response.getContentType());
    assertArrayEquals(png, response.getContent());
  }

  @Test
  void missingApiKey() {
    assertThrows(IllegalArgumentException.class, () -> CocomapClient.builder().apiKey("").build());
  }

  @Test
  void businessError() {
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request ->
                    fakeResponse(
                        request,
                        200,
                        "{\"ok\":false,\"error\":\"QUOTA_EXHAUSTED\",\"message\":\"额度不足\"}"
                            .getBytes(StandardCharsets.UTF_8)))
            .build();

    CocomapException ex =
        assertThrows(CocomapException.class, () -> client.getAmap().get("/v3/place/text", Map.of()));
    assertEquals("QUOTA_EXHAUSTED", ex.getError());
  }

  @Test
  void typedPlaceText() throws Exception {
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request ->
                    fakeResponse(
                        request, 200, "{\"ok\":true,\"data\":{\"status\":\"1\"}}".getBytes(StandardCharsets.UTF_8)))
            .build();

    CocomapResponse response = client.getAmap().placeText(Map.of("keywords", "公园"));
    assertEquals("1", response.getData().get("status"));
  }

  @Test
  void typedGraspDrivingUsesPost() throws Exception {
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request -> {
                  assertEquals("POST", request.method());
                  assertEquals("/v4/grasproad/driving", request.uri().getPath());
                  return fakeResponse(
                      request, 200, "{\"ok\":true,\"data\":{\"errcode\":0}}".getBytes(StandardCharsets.UTF_8));
                })
            .build();

    CocomapResponse response = client.getAmap().graspDriving(Map.of("points", "[{\"x\":1,\"y\":2}]"));
    assertTrue(response.isOk());
  }

  @Test
  void tencentBaiduProviderHeaders() {
    List<String> seen = new ArrayList<>();
    CocomapClient client =
        CocomapClient.builder()
            .apiKey("sk_coco_test")
            .baseUrl("https://example.test")
            .transport(
                request -> {
                  seen.add(request.headers().firstValue(CocomapClient.PROVIDER_HEADER).orElse(""));
                  return fakeResponse(
                      request, 200, "{\"ok\":true,\"data\":{}}".getBytes(StandardCharsets.UTF_8));
                })
            .build();

    client.getTencent().get("/ws/geocoder/v1/", Map.of("address", "广州"));
    client.getBaidu().get("/place/v2/search", Map.of("query", "公园"));
    assertEquals(List.of("tencent", "baidu"), seen);
  }

  private static HttpResponse<byte[]> fakeResponse(HttpRequest request, int status, byte[] body) {
    return fakeResponse(request, status, body, Map.of("Content-Type", List.of("application/json")));
  }

  private static HttpResponse<byte[]> fakeResponse(
      HttpRequest request, int status, byte[] body, Map<String, List<String>> headers) {
    return new HttpResponse<>() {
      @Override
      public int statusCode() {
        return status;
      }

      @Override
      public HttpRequest request() {
        return request;
      }

      @Override
      public byte[] body() {
        return body;
      }

      @Override
      public Optional<HttpResponse<byte[]>> previousResponse() {
        return Optional.empty();
      }

      @Override
      public java.net.http.HttpHeaders headers() {
        return java.net.http.HttpHeaders.of(headers, (a, b) -> true);
      }

      @Override
      public java.net.http.HttpClient.Version version() {
        return java.net.http.HttpClient.Version.HTTP_1_1;
      }

      @Override
      public Optional<javax.net.ssl.SSLSession> sslSession() {
        return Optional.empty();
      }

      @Override
      public java.net.URI uri() {
        return request.uri();
      }
    };
  }
}
