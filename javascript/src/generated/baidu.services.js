/** GENERATED from services.baidu.json — do not edit. */
/** @param {typeof import('../provider-client.js').ProviderClient} ClientClass */
export function attachBaiduMethods(ClientClass) {
  /** 地理编码 (GET /geocoding/v3/) */
  ClientClass.prototype.geocoding = function geocoding(params = {}) {
    return this.get("/geocoding/v3/", params);
  };
  /** 逆地理编码 (GET /reverse_geocoding/v3/) */
  ClientClass.prototype.reverseGeocoding = function reverseGeocoding(params = {}) {
    return this.get("/reverse_geocoding/v3/", params);
  };
  /** 地点检索 (GET /place/v2/search) */
  ClientClass.prototype.placeSearch = function placeSearch(params = {}) {
    return this.get("/place/v2/search", params);
  };
  /** 驾车路线规划（轻量） (GET /directionlite/v1/driving) */
  ClientClass.prototype.directionlite = function directionlite(params = {}) {
    return this.get("/directionlite/v1/driving", params);
  };
  /** IP 定位 (GET /location/ip) */
  ClientClass.prototype.locationIp = function locationIp(params = {}) {
    return this.get("/location/ip", params);
  };
  /** 地点输入提示 (GET /place/v2/suggestion) */
  ClientClass.prototype.placeSuggestion = function placeSuggestion(params = {}) {
    return this.get("/place/v2/suggestion", params);
  };
  /** 地点详情 (GET /place/v2/detail) */
  ClientClass.prototype.placeDetail = function placeDetail(params = {}) {
    return this.get("/place/v2/detail", params);
  };
  /** 步行路线规划（轻量） (GET /directionlite/v1/walking) */
  ClientClass.prototype.directionliteWalking = function directionliteWalking(params = {}) {
    return this.get("/directionlite/v1/walking", params);
  };
  /** 骑行路线规划（轻量） (GET /directionlite/v1/riding) */
  ClientClass.prototype.directionliteRiding = function directionliteRiding(params = {}) {
    return this.get("/directionlite/v1/riding", params);
  };
  /** 坐标转换 (GET /geoconv/v1/) */
  ClientClass.prototype.geoconv = function geoconv(params = {}) {
    return this.get("/geoconv/v1/", params);
  };
}
