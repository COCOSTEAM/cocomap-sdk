package cocomap

import "context"

// GENERATED from services.amap.json — do not edit.

// Amap 厂作用域客户端。
type Amap struct{ c *Client }

// Get JSON GET（自动带 X-Cocomap-Provider=amap）。
func (p *Amap) Get(ctx context.Context, path string, params map[string]string) (*Response, error) {
	return p.c.requestJSON(ctx, "GET", path, params, "", "amap")
}

// Post JSON POST。
func (p *Amap) Post(ctx context.Context, path string, params map[string]string, postBodyParam string) (*Response, error) {
	if postBodyParam == "" {
		return nil, errPostBodyParam()
	}
	return p.c.requestJSON(ctx, "POST", path, params, postBodyParam, "amap")
}

// GetBinary binary GET。
func (p *Amap) GetBinary(ctx context.Context, path string, params map[string]string) (*BinaryResponse, error) {
	return p.c.getBinaryProvider(ctx, path, params, "amap")
}

// PlaceText — 地点关键字搜索 (GET /v3/place/text)
func (p *Amap) PlaceText(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/place/text", params)
}

// PlaceAround — 地点周边搜索 (GET /v3/place/around)
func (p *Amap) PlaceAround(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/place/around", params)
}

// PlacePolygon — 地点多边形搜索 (GET /v3/place/polygon)
func (p *Amap) PlacePolygon(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/place/polygon", params)
}

// PlaceDetail — 地点详情查询 (GET /v3/place/detail)
func (p *Amap) PlaceDetail(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/place/detail", params)
}

// InputTips — 输入提示查询 (GET /v3/assistant/inputtips)
func (p *Amap) InputTips(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/assistant/inputtips", params)
}

// GeocodeGeo — 地理编码 (GET /v3/geocode/geo)
func (p *Amap) GeocodeGeo(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/geocode/geo", params)
}

// GeocodeRegeo — 逆地理编码 (GET /v3/geocode/regeo)
func (p *Amap) GeocodeRegeo(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/geocode/regeo", params)
}

// CoordinateConvert — 坐标转换 (GET /v3/assistant/coordinate/convert)
func (p *Amap) CoordinateConvert(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/assistant/coordinate/convert", params)
}

// District — 行政区划与边界轮廓 (GET /v3/config/district)
func (p *Amap) District(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/config/district", params)
}

// Ip — IP 定位查询 (GET /v3/ip)
func (p *Amap) Ip(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/ip", params)
}

// Distance — 距离测量 (GET /v3/distance)
func (p *Amap) Distance(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/distance", params)
}

// Driving — 驾车路线规划 (GET /v3/direction/driving)
func (p *Amap) Driving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/direction/driving", params)
}

// Bicycling — 骑行路线规划 (GET /v4/direction/bicycling)
func (p *Amap) Bicycling(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v4/direction/bicycling", params)
}

// Walking — 步行路线规划 (GET /v3/direction/walking)
func (p *Amap) Walking(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/direction/walking", params)
}

// Transit — 公交换乘路线规划 (GET /v3/direction/transit/integrated)
func (p *Amap) Transit(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/direction/transit/integrated", params)
}

// Electrobike — 电动车路线规划 (GET /v5/direction/electrobike)
func (p *Amap) Electrobike(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/direction/electrobike", params)
}

// Weather — 天气查询 (GET /v3/weather/weatherInfo)
func (p *Amap) Weather(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/weather/weatherInfo", params)
}

// TrafficCircle — 圆形区域路况查询 (GET /v3/traffic/status/circle)
func (p *Amap) TrafficCircle(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/traffic/status/circle", params)
}

// TrafficRectangle — 矩形区域路况查询 (GET /v3/traffic/status/rectangle)
func (p *Amap) TrafficRectangle(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/traffic/status/rectangle", params)
}

// BusStopid — 公交站 ID 查询 (GET /v3/bus/stopid)
func (p *Amap) BusStopid(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/bus/stopid", params)
}

// BusStopname — 公交站名称查询 (GET /v3/bus/stopname)
func (p *Amap) BusStopname(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/bus/stopname", params)
}

// BusLineid — 公交线路 ID 查询 (GET /v3/bus/lineid)
func (p *Amap) BusLineid(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/bus/lineid", params)
}

// BusLinename — 公交线路名称查询 (GET /v3/bus/linename)
func (p *Amap) BusLinename(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/bus/linename", params)
}

// AoiPolyline — AOI边界轮廓查询 (GET /v5/aoi/polyline)
func (p *Amap) AoiPolyline(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/aoi/polyline", params)
}

// TrafficRoad — 指定道路路况查询 (GET /v3/traffic/status/road)
func (p *Amap) TrafficRoad(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/traffic/status/road", params)
}

// V5Driving — 驾车路线规划2.0 (GET /v5/direction/driving)
func (p *Amap) V5Driving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/direction/driving", params)
}

// V5Walking — 步行路线规划2.0 (GET /v5/direction/walking)
func (p *Amap) V5Walking(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/direction/walking", params)
}

// V5Bicycling — 骑行路线规划2.0 (GET /v5/direction/bicycling)
func (p *Amap) V5Bicycling(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/direction/bicycling", params)
}

// V5Transit — 公交换乘路线规划2.0 (GET /v5/direction/transit/integrated)
func (p *Amap) V5Transit(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/direction/transit/integrated", params)
}

// V5PlaceText — 地点关键字搜索2.0 (GET /v5/place/text)
func (p *Amap) V5PlaceText(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/place/text", params)
}

// V5PlaceAround — 地点周边搜索2.0 (GET /v5/place/around)
func (p *Amap) V5PlaceAround(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/place/around", params)
}

// V5PlacePolygon — 地点多边形搜索2.0 (GET /v5/place/polygon)
func (p *Amap) V5PlacePolygon(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/place/polygon", params)
}

// V5PlaceDetail — 地点详情查询2.0 (GET /v5/place/detail)
func (p *Amap) V5PlaceDetail(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v5/place/detail", params)
}

// LogisticsDriving — 物流驾车路径规划 (GET /v3/logistics/direction/driving)
func (p *Amap) LogisticsDriving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v3/logistics/direction/driving", params)
}

// TruckDirection — 货车路径规划基础版 (GET /v4/direction/truck)
func (p *Amap) TruckDirection(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v4/direction/truck", params)
}

// TruckRoute — 货车路径规划高级版 (GET /v1/logistics/transport/route/direction/truck)
func (p *Amap) TruckRoute(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v1/logistics/transport/route/direction/truck", params)
}

// GraspDriving — 轨迹纠偏 (POST /v4/grasproad/driving)
func (p *Amap) GraspDriving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Post(ctx, "/v4/grasproad/driving", params, "points")
}

// EtdDriving — 未来出行驾车 (GET /v4/etd/driving)
func (p *Amap) EtdDriving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/v4/etd/driving", params)
}

// Staticmap — 静态地图 (GET /v3/staticmap)
func (p *Amap) Staticmap(ctx context.Context, params map[string]string) (*BinaryResponse, error) {
	return p.GetBinary(ctx, "/v3/staticmap", params)
}
