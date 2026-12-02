package com.cocomap.map;

import java.util.Map;

/** SDK 异常基类。 */
public class CocomapException extends RuntimeException {
  private final String error;
  private final Map<String, Object> meta;
  private final Integer statusCode;

  public CocomapException(String message, String error, Map<String, Object> meta, Integer statusCode) {
    super(message);
    this.error = error;
    this.meta = meta == null ? Map.of() : Map.copyOf(meta);
    this.statusCode = statusCode;
  }

  public String getError() {
    return error;
  }

  public Map<String, Object> getMeta() {
    return meta;
  }

  public Integer getStatusCode() {
    return statusCode;
  }
}

/** HTTP 层错误。 */
class CocomapHttpException extends CocomapException {
  CocomapHttpException(String message, String error, Map<String, Object> meta, Integer statusCode) {
    super(message, error, meta, statusCode);
  }
}

/** 业务错误（ok=false）。 */
class CocomapApiException extends CocomapException {
  CocomapApiException(String message, String error, Map<String, Object> meta, Integer statusCode) {
    super(message, error, meta, statusCode);
  }
}
