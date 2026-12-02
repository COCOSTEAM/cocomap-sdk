package com.cocomap.map;

import java.util.Map;

/** GENERATED from services.baidu.json — do not edit. */
public final class BaiduClient {
  private final CocomapClient root;

  BaiduClient(CocomapClient root) {
    this.root = root;
  }

  public String provider() {
    return "baidu";
  }

  public CocomapResponse get(String path, Map<String, ?> params) throws CocomapException {
    return root.requestJson("GET", path, params, null, "baidu");
  }

  public CocomapResponse post(String path, Map<String, ?> params, String postBodyParam)
      throws CocomapException {
    if (postBodyParam == null || postBodyParam.isBlank()) {
      throw new IllegalArgumentException("POST 必须提供 postBodyParam");
    }
    return root.requestJson("POST", path, params, postBodyParam.trim(), "baidu");
  }

  public CocomapBinaryResponse getBinary(String path, Map<String, ?> params) throws CocomapException {
    return root.requestBinary(path, params, "baidu");
  }

  /** 地理编码 */
  public CocomapResponse geocoding(Map<String, ?> params) throws CocomapException {
    return get("/geocoding/v3/", params);
  }

  /** 逆地理编码 */
  public CocomapResponse reverseGeocoding(Map<String, ?> params) throws CocomapException {
    return get("/reverse_geocoding/v3/", params);
  }

  /** 地点检索 */
  public CocomapResponse placeSearch(Map<String, ?> params) throws CocomapException {
    return get("/place/v2/search", params);
  }

  /** 驾车路线规划（轻量） */
  public CocomapResponse directionlite(Map<String, ?> params) throws CocomapException {
    return get("/directionlite/v1/driving", params);
  }

  /** IP 定位 */
  public CocomapResponse locationIp(Map<String, ?> params) throws CocomapException {
    return get("/location/ip", params);
  }

  /** 地点输入提示 */
  public CocomapResponse placeSuggestion(Map<String, ?> params) throws CocomapException {
    return get("/place/v2/suggestion", params);
  }

  /** 地点详情 */
  public CocomapResponse placeDetail(Map<String, ?> params) throws CocomapException {
    return get("/place/v2/detail", params);
  }

  /** 步行路线规划（轻量） */
  public CocomapResponse directionliteWalking(Map<String, ?> params) throws CocomapException {
    return get("/directionlite/v1/walking", params);
  }

  /** 骑行路线规划（轻量） */
  public CocomapResponse directionliteRiding(Map<String, ?> params) throws CocomapException {
    return get("/directionlite/v1/riding", params);
  }

  /** 坐标转换 */
  public CocomapResponse geoconv(Map<String, ?> params) throws CocomapException {
    return get("/geoconv/v1/", params);
  }

}
