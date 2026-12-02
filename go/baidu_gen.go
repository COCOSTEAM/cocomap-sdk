package cocomap

import "context"

// GENERATED from services.baidu.json — do not edit.

// Baidu 厂作用域客户端。
type Baidu struct{ c *Client }

// Get JSON GET（自动带 X-Cocomap-Provider=baidu）。
func (p *Baidu) Get(ctx context.Context, path string, params map[string]string) (*Response, error) {
	return p.c.requestJSON(ctx, "GET", path, params, "", "baidu")
}

// Post JSON POST。
func (p *Baidu) Post(ctx context.Context, path string, params map[string]string, postBodyParam string) (*Response, error) {
	if postBodyParam == "" {
		return nil, errPostBodyParam()
	}
	return p.c.requestJSON(ctx, "POST", path, params, postBodyParam, "baidu")
}

// GetBinary binary GET。
func (p *Baidu) GetBinary(ctx context.Context, path string, params map[string]string) (*BinaryResponse, error) {
	return p.c.getBinaryProvider(ctx, path, params, "baidu")
}

// Geocoding — 地理编码 (GET /geocoding/v3/)
func (p *Baidu) Geocoding(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/geocoding/v3/", params)
}

// ReverseGeocoding — 逆地理编码 (GET /reverse_geocoding/v3/)
func (p *Baidu) ReverseGeocoding(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/reverse_geocoding/v3/", params)
}

// PlaceSearch — 地点检索 (GET /place/v2/search)
func (p *Baidu) PlaceSearch(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/place/v2/search", params)
}

// Directionlite — 驾车路线规划（轻量） (GET /directionlite/v1/driving)
func (p *Baidu) Directionlite(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/directionlite/v1/driving", params)
}

// LocationIp — IP 定位 (GET /location/ip)
func (p *Baidu) LocationIp(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/location/ip", params)
}

// PlaceSuggestion — 地点输入提示 (GET /place/v2/suggestion)
func (p *Baidu) PlaceSuggestion(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/place/v2/suggestion", params)
}

// PlaceDetail — 地点详情 (GET /place/v2/detail)
func (p *Baidu) PlaceDetail(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/place/v2/detail", params)
}

// DirectionliteWalking — 步行路线规划（轻量） (GET /directionlite/v1/walking)
func (p *Baidu) DirectionliteWalking(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/directionlite/v1/walking", params)
}

// DirectionliteRiding — 骑行路线规划（轻量） (GET /directionlite/v1/riding)
func (p *Baidu) DirectionliteRiding(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/directionlite/v1/riding", params)
}

// Geoconv — 坐标转换 (GET /geoconv/v1/)
func (p *Baidu) Geoconv(ctx context.Context, params map[string]string) (*Response, error) {
	return p.Get(ctx, "/geoconv/v1/", params)
}
