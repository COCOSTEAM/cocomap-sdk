/** GENERATED from services.tencent.json — do not edit. */
/** @param {typeof import('../provider-client.js').ProviderClient} ClientClass */
export function attachTencentMethods(ClientClass) {
  /** 地址解析 / 逆地址解析 (GET /ws/geocoder/v1/) */
  ClientClass.prototype.geocoder = function geocoder(params = {}) {
    return this.get("/ws/geocoder/v1/", params);
  };
  /** 地点搜索 (GET /ws/place/v1/search) */
  ClientClass.prototype.placeSearch = function placeSearch(params = {}) {
    return this.get("/ws/place/v1/search", params);
  };
  /** 关键词输入提示 (GET /ws/place/v1/suggestion) */
  ClientClass.prototype.placeSuggestion = function placeSuggestion(params = {}) {
    return this.get("/ws/place/v1/suggestion", params);
  };
  /** 周边推荐 (GET /ws/place/v1/explore) */
  ClientClass.prototype.placeExplore = function placeExplore(params = {}) {
    return this.get("/ws/place/v1/explore", params);
  };
  /** 地点详情 (GET /ws/place/v1/detail) */
  ClientClass.prototype.placeDetail = function placeDetail(params = {}) {
    return this.get("/ws/place/v1/detail", params);
  };
  /** 多边形范围搜索 (GET /ws/place/v1/search_by_polygon) */
  ClientClass.prototype.placeSearchPolygon = function placeSearchPolygon(params = {}) {
    return this.get("/ws/place/v1/search_by_polygon", params);
  };
  /** 行政区划列表 (GET /ws/district/v1/list) */
  ClientClass.prototype.districtList = function districtList(params = {}) {
    return this.get("/ws/district/v1/list", params);
  };
  /** 行政区划子级 (GET /ws/district/v1/getchildren) */
  ClientClass.prototype.districtChildren = function districtChildren(params = {}) {
    return this.get("/ws/district/v1/getchildren", params);
  };
  /** 行政区划搜索 (GET /ws/district/v1/search) */
  ClientClass.prototype.districtSearch = function districtSearch(params = {}) {
    return this.get("/ws/district/v1/search", params);
  };
  /** 驾车路线规划 (GET /ws/direction/v1/driving/) */
  ClientClass.prototype.directionDriving = function directionDriving(params = {}) {
    return this.get("/ws/direction/v1/driving/", params);
  };
  /** 步行路线规划 (GET /ws/direction/v1/walking/) */
  ClientClass.prototype.directionWalking = function directionWalking(params = {}) {
    return this.get("/ws/direction/v1/walking/", params);
  };
  /** 骑行路线规划 (GET /ws/direction/v1/bicycling/) */
  ClientClass.prototype.directionBicycling = function directionBicycling(params = {}) {
    return this.get("/ws/direction/v1/bicycling/", params);
  };
  /** 电动自行车路线规划 (GET /ws/direction/v1/ebicycling/) */
  ClientClass.prototype.directionEbicycling = function directionEbicycling(params = {}) {
    return this.get("/ws/direction/v1/ebicycling/", params);
  };
  /** 公交路线规划 (GET /ws/direction/v1/transit/) */
  ClientClass.prototype.directionTransit = function directionTransit(params = {}) {
    return this.get("/ws/direction/v1/transit/", params);
  };
  /** 距离矩阵 (GET /ws/distance/v1/matrix) */
  ClientClass.prototype.distanceMatrix = function distanceMatrix(params = {}) {
    return this.get("/ws/distance/v1/matrix", params);
  };
  /** IP 定位 (GET /ws/location/v1/ip) */
  ClientClass.prototype.locationIp = function locationIp(params = {}) {
    return this.get("/ws/location/v1/ip", params);
  };
  /** 坐标转换 (GET /ws/coord/v1/translate) */
  ClientClass.prototype.coordTranslate = function coordTranslate(params = {}) {
    return this.get("/ws/coord/v1/translate", params);
  };
  /** 天气查询 (GET /ws/weather/v1/) */
  ClientClass.prototype.weather = function weather(params = {}) {
    return this.get("/ws/weather/v1/", params);
  };
}
