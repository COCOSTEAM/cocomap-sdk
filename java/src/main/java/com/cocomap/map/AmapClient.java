package com.cocomap.map;

import java.util.Map;

/** GENERATED from services.amap.json — do not edit. */
public final class AmapClient {
  private final CocomapClient root;

  AmapClient(CocomapClient root) {
    this.root = root;
  }

  public String provider() {
    return "amap";
  }

  public CocomapResponse get(String path, Map<String, ?> params) throws CocomapException {
    return root.requestJson("GET", path, params, null, "amap");
  }

  public CocomapResponse post(String path, Map<String, ?> params, String postBodyParam)
      throws CocomapException {
    if (postBodyParam == null || postBodyParam.isBlank()) {
      throw new IllegalArgumentException("POST 必须提供 postBodyParam");
    }
    return root.requestJson("POST", path, params, postBodyParam.trim(), "amap");
  }

  public CocomapBinaryResponse getBinary(String path, Map<String, ?> params) throws CocomapException {
    return root.requestBinary(path, params, "amap");
  }

  /** 地点关键字搜索 */
  public CocomapResponse placeText(Map<String, ?> params) throws CocomapException {
    return get("/v3/place/text", params);
  }

  /** 地点周边搜索 */
  public CocomapResponse placeAround(Map<String, ?> params) throws CocomapException {
    return get("/v3/place/around", params);
  }

  /** 地点多边形搜索 */
  public CocomapResponse placePolygon(Map<String, ?> params) throws CocomapException {
    return get("/v3/place/polygon", params);
  }

  /** 地点详情查询 */
  public CocomapResponse placeDetail(Map<String, ?> params) throws CocomapException {
    return get("/v3/place/detail", params);
  }

  /** 输入提示查询 */
  public CocomapResponse inputTips(Map<String, ?> params) throws CocomapException {
    return get("/v3/assistant/inputtips", params);
  }

  /** 地理编码 */
  public CocomapResponse geocodeGeo(Map<String, ?> params) throws CocomapException {
    return get("/v3/geocode/geo", params);
  }

  /** 逆地理编码 */
  public CocomapResponse geocodeRegeo(Map<String, ?> params) throws CocomapException {
    return get("/v3/geocode/regeo", params);
  }

  /** 坐标转换 */
  public CocomapResponse coordinateConvert(Map<String, ?> params) throws CocomapException {
    return get("/v3/assistant/coordinate/convert", params);
  }

  /** 行政区划与边界轮廓 */
  public CocomapResponse district(Map<String, ?> params) throws CocomapException {
    return get("/v3/config/district", params);
  }

  /** IP 定位查询 */
  public CocomapResponse ip(Map<String, ?> params) throws CocomapException {
    return get("/v3/ip", params);
  }

  /** 距离测量 */
  public CocomapResponse distance(Map<String, ?> params) throws CocomapException {
    return get("/v3/distance", params);
  }

  /** 驾车路线规划 */
  public CocomapResponse driving(Map<String, ?> params) throws CocomapException {
    return get("/v3/direction/driving", params);
  }

  /** 骑行路线规划 */
  public CocomapResponse bicycling(Map<String, ?> params) throws CocomapException {
    return get("/v4/direction/bicycling", params);
  }

  /** 步行路线规划 */
  public CocomapResponse walking(Map<String, ?> params) throws CocomapException {
    return get("/v3/direction/walking", params);
  }

  /** 公交换乘路线规划 */
  public CocomapResponse transit(Map<String, ?> params) throws CocomapException {
    return get("/v3/direction/transit/integrated", params);
  }

  /** 电动车路线规划 */
  public CocomapResponse electrobike(Map<String, ?> params) throws CocomapException {
    return get("/v5/direction/electrobike", params);
  }

  /** 天气查询 */
  public CocomapResponse weather(Map<String, ?> params) throws CocomapException {
    return get("/v3/weather/weatherInfo", params);
  }

  /** 圆形区域路况查询 */
  public CocomapResponse trafficCircle(Map<String, ?> params) throws CocomapException {
    return get("/v3/traffic/status/circle", params);
  }

  /** 矩形区域路况查询 */
  public CocomapResponse trafficRectangle(Map<String, ?> params) throws CocomapException {
    return get("/v3/traffic/status/rectangle", params);
  }

  /** 公交站 ID 查询 */
  public CocomapResponse busStopid(Map<String, ?> params) throws CocomapException {
    return get("/v3/bus/stopid", params);
  }

  /** 公交站名称查询 */
  public CocomapResponse busStopname(Map<String, ?> params) throws CocomapException {
    return get("/v3/bus/stopname", params);
  }

  /** 公交线路 ID 查询 */
  public CocomapResponse busLineid(Map<String, ?> params) throws CocomapException {
    return get("/v3/bus/lineid", params);
  }

  /** 公交线路名称查询 */
  public CocomapResponse busLinename(Map<String, ?> params) throws CocomapException {
    return get("/v3/bus/linename", params);
  }

  /** AOI边界轮廓查询 */
  public CocomapResponse aoiPolyline(Map<String, ?> params) throws CocomapException {
    return get("/v5/aoi/polyline", params);
  }

  /** 指定道路路况查询 */
  public CocomapResponse trafficRoad(Map<String, ?> params) throws CocomapException {
    return get("/v3/traffic/status/road", params);
  }

  /** 驾车路线规划2.0 */
  public CocomapResponse v5Driving(Map<String, ?> params) throws CocomapException {
    return get("/v5/direction/driving", params);
  }

  /** 步行路线规划2.0 */
  public CocomapResponse v5Walking(Map<String, ?> params) throws CocomapException {
    return get("/v5/direction/walking", params);
  }

  /** 骑行路线规划2.0 */
  public CocomapResponse v5Bicycling(Map<String, ?> params) throws CocomapException {
    return get("/v5/direction/bicycling", params);
  }

  /** 公交换乘路线规划2.0 */
  public CocomapResponse v5Transit(Map<String, ?> params) throws CocomapException {
    return get("/v5/direction/transit/integrated", params);
  }

  /** 地点关键字搜索2.0 */
  public CocomapResponse v5PlaceText(Map<String, ?> params) throws CocomapException {
    return get("/v5/place/text", params);
  }

  /** 地点周边搜索2.0 */
  public CocomapResponse v5PlaceAround(Map<String, ?> params) throws CocomapException {
    return get("/v5/place/around", params);
  }

  /** 地点多边形搜索2.0 */
  public CocomapResponse v5PlacePolygon(Map<String, ?> params) throws CocomapException {
    return get("/v5/place/polygon", params);
  }

  /** 地点详情查询2.0 */
  public CocomapResponse v5PlaceDetail(Map<String, ?> params) throws CocomapException {
    return get("/v5/place/detail", params);
  }

  /** 物流驾车路径规划 */
  public CocomapResponse logisticsDriving(Map<String, ?> params) throws CocomapException {
    return get("/v3/logistics/direction/driving", params);
  }

  /** 货车路径规划基础版 */
  public CocomapResponse truckDirection(Map<String, ?> params) throws CocomapException {
    return get("/v4/direction/truck", params);
  }

  /** 货车路径规划高级版 */
  public CocomapResponse truckRoute(Map<String, ?> params) throws CocomapException {
    return get("/v1/logistics/transport/route/direction/truck", params);
  }

  /** 轨迹纠偏 */
  public CocomapResponse graspDriving(Map<String, ?> params) throws CocomapException {
    return post("/v4/grasproad/driving", params, "points");
  }

  /** 未来出行驾车 */
  public CocomapResponse etdDriving(Map<String, ?> params) throws CocomapException {
    return get("/v4/etd/driving", params);
  }

  /** 静态地图 */
  public CocomapBinaryResponse staticmap(Map<String, ?> params) throws CocomapException {
    return getBinary("/v3/staticmap", params);
  }

}
