package cocomap

// Response 开放 API JSON 成功响应。
type Response struct {
	OK   bool
	Data map[string]any
	Raw  map[string]any
}

// BinaryResponse binary 成功响应（静态图等）。
type BinaryResponse struct {
	OK          bool
	ContentType string
	Bytes       []byte
}

func newResponse(raw map[string]any) *Response {
	if raw == nil {
		raw = map[string]any{}
	}
	data, _ := raw["data"].(map[string]any)
	ok, _ := raw["ok"].(bool)
	return &Response{
		OK:   ok,
		Data: data,
		Raw:  raw,
	}
}
