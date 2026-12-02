package cocomap

import "context"

// GENERATED from services.tencent.json — do not edit.

// Tencent 厂作用域客户端。
type Tencent struct{ c *Client }

// Get JSON GET（自动带 X-Cocomap-Provider=tencent）。
func (p *Tencent) Get(ctx context.Context, path string, params map[string]string) (*Response, error) {
	return p.c.requestJSON(ctx, "GET", path, params, "", "tencent")
}

// Post JSON POST。
func (p *Tencent) Post(ctx context.Context, path string, params map[string]string, postBodyParam string) (*Response, error) {
	if postBodyParam == "" {
		return nil, errPostBodyParam()
	}
	return p.c.requestJSON(ctx, "POST", path, params, postBodyParam, "tencent")
}

// GetBinary binary GET。
func (p *Tencent) GetBinary(ctx context.Context, path string, params map[string]string) (*BinaryResponse, error) {
	return p.c.getBinaryProvider(ctx, path, params, "tencent")
}

// Geocoder — 地址解析 / 逆地址解析 (GET /ws/geocoder/v1/)
func (p *Tencent) Geocoder(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/geocoder/v1/", params)
}

// PlaceSearch — 地点搜索 (GET /ws/place/v1/search)
func (p *Tencent) PlaceSearch(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/place/v1/search", params)
}

// PlaceSuggestion — 关键词输入提示 (GET /ws/place/v1/suggestion)
func (p *Tencent) PlaceSuggestion(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/place/v1/suggestion", params)
}

// PlaceExplore — 周边推荐 (GET /ws/place/v1/explore)
func (p *Tencent) PlaceExplore(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/place/v1/explore", params)
}

// PlaceDetail — 地点详情 (GET /ws/place/v1/detail)
func (p *Tencent) PlaceDetail(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/place/v1/detail", params)
}

// PlaceSearchPolygon — 多边形范围搜索 (GET /ws/place/v1/search_by_polygon)
func (p *Tencent) PlaceSearchPolygon(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/place/v1/search_by_polygon", params)
}

// DistrictList — 行政区划列表 (GET /ws/district/v1/list)
func (p *Tencent) DistrictList(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/district/v1/list", params)
}

// DistrictChildren — 行政区划子级 (GET /ws/district/v1/getchildren)
func (p *Tencent) DistrictChildren(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/district/v1/getchildren", params)
}

// DistrictSearch — 行政区划搜索 (GET /ws/district/v1/search)
func (p *Tencent) DistrictSearch(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/district/v1/search", params)
}

// DirectionDriving — 驾车路线规划 (GET /ws/direction/v1/driving/)
func (p *Tencent) DirectionDriving(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/direction/v1/driving/", params)
}

// DirectionWalking — 步行路线规划 (GET /ws/direction/v1/walking/)
func (p *Tencent) DirectionWalking(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/direction/v1/walking/", params)
}

// DirectionBicycling — 骑行路线规划 (GET /ws/direction/v1/bicycling/)
func (p *Tencent) DirectionBicycling(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/direction/v1/bicycling/", params)
}

// DirectionEbicycling — 电动自行车路线规划 (GET /ws/direction/v1/ebicycling/)
func (p *Tencent) DirectionEbicycling(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/direction/v1/ebicycling/", params)
}

// DirectionTransit — 公交路线规划 (GET /ws/direction/v1/transit/)
func (p *Tencent) DirectionTransit(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/direction/v1/transit/", params)
}

// DistanceMatrix — 距离矩阵 (GET /ws/distance/v1/matrix)
func (p *Tencent) DistanceMatrix(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/distance/v1/matrix", params)
}

// LocationIp — IP 定位 (GET /ws/location/v1/ip)
func (p *Tencent) LocationIp(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/location/v1/ip", params)
}

// CoordTranslate — 坐标转换 (GET /ws/coord/v1/translate)
func (p *Tencent) CoordTranslate(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/coord/v1/translate", params)
}

// Weather — 天气查询 (GET /ws/weather/v1/)
func (p *Tencent) Weather(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/ws/weather/v1/", params)
}
