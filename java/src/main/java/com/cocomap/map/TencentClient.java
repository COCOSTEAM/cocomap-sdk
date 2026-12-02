package com.cocomap.map;

import java.util.Map;

/** GENERATED from services.tencent.json — do not edit. */
public final class TencentClient {
  private final CocomapClient root;

  TencentClient(CocomapClient root) {
    this.root = root;
  }

  public String provider() {
    return "tencent";
  }

  public CocomapResponse get(String path, Map<String, ?> params) throws CocomapException {
    return root.requestJson("GET", path, params, null, "tencent");
  }

  public CocomapResponse post(String path, Map<String, ?> params, String postBodyParam)
      throws CocomapException {
    if (postBodyParam == null || postBodyParam.isBlank()) {
      throw new IllegalArgumentException("POST 必须提供 postBodyParam");
    }
    return root.requestJson("POST", path, params, postBodyParam.trim(), "tencent");
  }

  public CocomapBinaryResponse getBinary(String path, Map<String, ?> params) throws CocomapException {
    return root.requestBinary(path, params, "tencent");
  }

  /** 地址解析 / 逆地址解析 */
  public CocomapResponse geocoder(Map<String, ?> params) throws CocomapException {
    return get("/ws/geocoder/v1/", params);
  }

  /** 地点搜索 */
  public CocomapResponse placeSearch(Map<String, ?> params) throws CocomapException {
    return get("/ws/place/v1/search", params);
  }

  /** 关键词输入提示 */
  public CocomapResponse placeSuggestion(Map<String, ?> params) throws CocomapException {
    return get("/ws/place/v1/suggestion", params);
  }

  /** 周边推荐 */
  public CocomapResponse placeExplore(Map<String, ?> params) throws CocomapException {
    return get("/ws/place/v1/explore", params);
  }

  /** 地点详情 */
  public CocomapResponse placeDetail(Map<String, ?> params) throws CocomapException {
    return get("/ws/place/v1/detail", params);
  }

  /** 多边形范围搜索 */
  public CocomapResponse placeSearchPolygon(Map<String, ?> params) throws CocomapException {
    return get("/ws/place/v1/search_by_polygon", params);
  }

  /** 行政区划列表 */
  public CocomapResponse districtList(Map<String, ?> params) throws CocomapException {
    return get("/ws/district/v1/list", params);
  }

  /** 行政区划子级 */
  public CocomapResponse districtChildren(Map<String, ?> params) throws CocomapException {
    return get("/ws/district/v1/getchildren", params);
  }

  /** 行政区划搜索 */
  public CocomapResponse districtSearch(Map<String, ?> params) throws CocomapException {
    return get("/ws/district/v1/search", params);
  }

  /** 驾车路线规划 */
  public CocomapResponse directionDriving(Map<String, ?> params) throws CocomapException {
    return get("/ws/direction/v1/driving/", params);
  }

  /** 步行路线规划 */
  public CocomapResponse directionWalking(Map<String, ?> params) throws CocomapException {
    return get("/ws/direction/v1/walking/", params);
  }

  /** 骑行路线规划 */
  public CocomapResponse directionBicycling(Map<String, ?> params) throws CocomapException {
    return get("/ws/direction/v1/bicycling/", params);
  }

  /** 电动自行车路线规划 */
  public CocomapResponse directionEbicycling(Map<String, ?> params) throws CocomapException {
    return get("/ws/direction/v1/ebicycling/", params);
  }

  /** 公交路线规划 */
  public CocomapResponse directionTransit(Map<String, ?> params) throws CocomapException {
    return get("/ws/direction/v1/transit/", params);
  }

  /** 距离矩阵 */
  public CocomapResponse distanceMatrix(Map<String, ?> params) throws CocomapException {
    return get("/ws/distance/v1/matrix", params);
  }

  /** IP 定位 */
  public CocomapResponse locationIp(Map<String, ?> params) throws CocomapException {
    return get("/ws/location/v1/ip", params);
  }

  /** 坐标转换 */
  public CocomapResponse coordTranslate(Map<String, ?> params) throws CocomapException {
    return get("/ws/coord/v1/translate", params);
  }

  /** 天气查询 */
  public CocomapResponse weather(Map<String, ?> params) throws CocomapException {
    return get("/ws/weather/v1/", params);
  }

}
