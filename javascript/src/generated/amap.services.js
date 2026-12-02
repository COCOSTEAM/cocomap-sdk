/** GENERATED from services.amap.json — do not edit. */
/** @param {typeof import('../provider-client.js').ProviderClient} ClientClass */
export function attachAmapMethods(ClientClass) {
  /** 地点关键字搜索 (GET /v3/place/text) */
  ClientClass.prototype.placeText = function placeText(params = {}) {
    return this.get("/v3/place/text", params);
  };
  /** 地点周边搜索 (GET /v3/place/around) */
  ClientClass.prototype.placeAround = function placeAround(params = {}) {
    return this.get("/v3/place/around", params);
  };
  /** 地点多边形搜索 (GET /v3/place/polygon) */
  ClientClass.prototype.placePolygon = function placePolygon(params = {}) {
    return this.get("/v3/place/polygon", params);
  };
  /** 地点详情查询 (GET /v3/place/detail) */
  ClientClass.prototype.placeDetail = function placeDetail(params = {}) {
    return this.get("/v3/place/detail", params);
  };
  /** 输入提示查询 (GET /v3/assistant/inputtips) */
  ClientClass.prototype.inputTips = function inputTips(params = {}) {
    return this.get("/v3/assistant/inputtips", params);
  };
  /** 地理编码 (GET /v3/geocode/geo) */
  ClientClass.prototype.geocodeGeo = function geocodeGeo(params = {}) {
    return this.get("/v3/geocode/geo", params);
  };
  /** 逆地理编码 (GET /v3/geocode/regeo) */
  ClientClass.prototype.geocodeRegeo = function geocodeRegeo(params = {}) {
    return this.get("/v3/geocode/regeo", params);
  };
  /** 坐标转换 (GET /v3/assistant/coordinate/convert) */
  ClientClass.prototype.coordinateConvert = function coordinateConvert(params = {}) {
    return this.get("/v3/assistant/coordinate/convert", params);
  };
  /** 行政区划与边界轮廓 (GET /v3/config/district) */
  ClientClass.prototype.district = function district(params = {}) {
    return this.get("/v3/config/district", params);
  };
  /** IP 定位查询 (GET /v3/ip) */
  ClientClass.prototype.ip = function ip(params = {}) {
    return this.get("/v3/ip", params);
  };
  /** 距离测量 (GET /v3/distance) */
  ClientClass.prototype.distance = function distance(params = {}) {
    return this.get("/v3/distance", params);
  };
  /** 驾车路线规划 (GET /v3/direction/driving) */
  ClientClass.prototype.driving = function driving(params = {}) {
    return this.get("/v3/direction/driving", params);
  };
  /** 骑行路线规划 (GET /v4/direction/bicycling) */
  ClientClass.prototype.bicycling = function bicycling(params = {}) {
    return this.get("/v4/direction/bicycling", params);
  };
  /** 步行路线规划 (GET /v3/direction/walking) */
  ClientClass.prototype.walking = function walking(params = {}) {
    return this.get("/v3/direction/walking", params);
  };
  /** 公交换乘路线规划 (GET /v3/direction/transit/integrated) */
  ClientClass.prototype.transit = function transit(params = {}) {
    return this.get("/v3/direction/transit/integrated", params);
  };
  /** 电动车路线规划 (GET /v5/direction/electrobike) */
  ClientClass.prototype.electrobike = function electrobike(params = {}) {
    return this.get("/v5/direction/electrobike", params);
  };
  /** 天气查询 (GET /v3/weather/weatherInfo) */
  ClientClass.prototype.weather = function weather(params = {}) {
    return this.get("/v3/weather/weatherInfo", params);
  };
  /** 圆形区域路况查询 (GET /v3/traffic/status/circle) */
  ClientClass.prototype.trafficCircle = function trafficCircle(params = {}) {
    return this.get("/v3/traffic/status/circle", params);
  };
  /** 矩形区域路况查询 (GET /v3/traffic/status/rectangle) */
  ClientClass.prototype.trafficRectangle = function trafficRectangle(params = {}) {
    return this.get("/v3/traffic/status/rectangle", params);
  };
  /** 公交站 ID 查询 (GET /v3/bus/stopid) */
  ClientClass.prototype.busStopid = function busStopid(params = {}) {
    return this.get("/v3/bus/stopid", params);
  };
  /** 公交站名称查询 (GET /v3/bus/stopname) */
  ClientClass.prototype.busStopname = function busStopname(params = {}) {
    return this.get("/v3/bus/stopname", params);
  };
  /** 公交线路 ID 查询 (GET /v3/bus/lineid) */
  ClientClass.prototype.busLineid = function busLineid(params = {}) {
    return this.get("/v3/bus/lineid", params);
  };
  /** 公交线路名称查询 (GET /v3/bus/linename) */
  ClientClass.prototype.busLinename = function busLinename(params = {}) {
    return this.get("/v3/bus/linename", params);
  };
  /** AOI边界轮廓查询 (GET /v5/aoi/polyline) */
  ClientClass.prototype.aoiPolyline = function aoiPolyline(params = {}) {
    return this.get("/v5/aoi/polyline", params);
  };
  /** 指定道路路况查询 (GET /v3/traffic/status/road) */
  ClientClass.prototype.trafficRoad = function trafficRoad(params = {}) {
    return this.get("/v3/traffic/status/road", params);
  };
  /** 驾车路线规划2.0 (GET /v5/direction/driving) */
  ClientClass.prototype.v5Driving = function v5Driving(params = {}) {
    return this.get("/v5/direction/driving", params);
  };
  /** 步行路线规划2.0 (GET /v5/direction/walking) */
  ClientClass.prototype.v5Walking = function v5Walking(params = {}) {
    return this.get("/v5/direction/walking", params);
  };
  /** 骑行路线规划2.0 (GET /v5/direction/bicycling) */
  ClientClass.prototype.v5Bicycling = function v5Bicycling(params = {}) {
    return this.get("/v5/direction/bicycling", params);
  };
  /** 公交换乘路线规划2.0 (GET /v5/direction/transit/integrated) */
  ClientClass.prototype.v5Transit = function v5Transit(params = {}) {
    return this.get("/v5/direction/transit/integrated", params);
  };
  /** 地点关键字搜索2.0 (GET /v5/place/text) */
  ClientClass.prototype.v5PlaceText = function v5PlaceText(params = {}) {
    return this.get("/v5/place/text", params);
  };
  /** 地点周边搜索2.0 (GET /v5/place/around) */
  ClientClass.prototype.v5PlaceAround = function v5PlaceAround(params = {}) {
    return this.get("/v5/place/around", params);
  };
  /** 地点多边形搜索2.0 (GET /v5/place/polygon) */
  ClientClass.prototype.v5PlacePolygon = function v5PlacePolygon(params = {}) {
    return this.get("/v5/place/polygon", params);
  };
  /** 地点详情查询2.0 (GET /v5/place/detail) */
  ClientClass.prototype.v5PlaceDetail = function v5PlaceDetail(params = {}) {
    return this.get("/v5/place/detail", params);
  };
  /** 物流驾车路径规划 (GET /v3/logistics/direction/driving) */
  ClientClass.prototype.logisticsDriving = function logisticsDriving(params = {}) {
    return this.get("/v3/logistics/direction/driving", params);
  };
  /** 货车路径规划基础版 (GET /v4/direction/truck) */
  ClientClass.prototype.truckDirection = function truckDirection(params = {}) {
    return this.get("/v4/direction/truck", params);
  };
  /** 货车路径规划高级版 (GET /v1/logistics/transport/route/direction/truck) */
  ClientClass.prototype.truckRoute = function truckRoute(params = {}) {
    return this.get("/v1/logistics/transport/route/direction/truck", params);
  };
  /** 轨迹纠偏 (POST /v4/grasproad/driving) */
  ClientClass.prototype.graspDriving = function graspDriving(params = {}) {
    return this.post("/v4/grasproad/driving", params, "points");
  };
  /** 未来出行驾车 (GET /v4/etd/driving) */
  ClientClass.prototype.etdDriving = function etdDriving(params = {}) {
    return this.get("/v4/etd/driving", params);
  };
  /** 静态地图 (GET /v3/staticmap) */
  ClientClass.prototype.staticmap = function staticmap(params = {}) {
    return this.getBinary("/v3/staticmap", params);
  };
}
