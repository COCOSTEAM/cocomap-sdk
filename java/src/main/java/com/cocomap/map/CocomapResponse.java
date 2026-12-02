package com.cocomap.map;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** 开放 API 成功响应。 */
public final class CocomapResponse {
  private final boolean ok;
  private final Map<String, Object> data;
  private final Map<String, Object> raw;

  CocomapResponse(Map<String, Object> raw) {
    this.raw = Collections.unmodifiableMap(new LinkedHashMap<>(raw));
    this.ok = Boolean.TRUE.equals(raw.get("ok"));
    this.data = castMap(raw.get("data"));
  }

  public boolean isOk() {
    return ok;
  }

  public Map<String, Object> getData() {
    return data;
  }

  public Map<String, Object> getRaw() {
    return raw;
  }

  @SuppressWarnings("unchecked")
  private static Map<String, Object> castMap(Object value) {
    if (value instanceof Map) {
      Map<?, ?> map = (Map<?, ?>) value;
      Map<String, Object> out = new LinkedHashMap<>();
      for (Map.Entry<?, ?> entry : map.entrySet()) {
        out.put(String.valueOf(entry.getKey()), entry.getValue());
      }
      return Collections.unmodifiableMap(out);
    }
    return Map.of();
  }

  @Override
  public String toString() {
    return "CocomapResponse{ok=" + ok + "}";
  }
}
