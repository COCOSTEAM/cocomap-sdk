package cocomap

import (
	"bytes"
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"os"
	"strings"
	"time"
)

const (
	DefaultBaseURL  = "https://map.culture09.xyz"
	SDKVersion      = "2.0.0"
	ProviderHeader  = "X-Cocomap-Provider"
	defaultTimeout  = 20 * time.Second
)

// Client 可可地图 Open API 客户端（v2：厂命名空间）。
type Client struct {
	apiKey     string
	baseURL    string
	httpClient *http.Client
	userAgent  string

	Amap    *Amap
	Tencent *Tencent
	Baidu   *Baidu
}

// Option 客户端配置项。
type Option func(*Client)

// WithAPIKey 设置 API Key。
func WithAPIKey(apiKey string) Option {
	return func(c *Client) { c.apiKey = apiKey }
}

// WithBaseURL 设置网关地址。
func WithBaseURL(baseURL string) Option {
	return func(c *Client) { c.baseURL = strings.TrimRight(baseURL, "/") }
}

// WithHTTPClient 自定义 HTTP 客户端。
func WithHTTPClient(httpClient *http.Client) Option {
	return func(c *Client) { c.httpClient = httpClient }
}

// New 创建客户端。
func New(opts ...Option) (*Client, error) {
	c := &Client{
		apiKey:    os.Getenv("COCOMAP_API_KEY"),
		baseURL:   strings.TrimRight(envOr("COCOMAP_BASE_URL", DefaultBaseURL), "/"),
		userAgent: "cocomap-go/" + SDKVersion,
		httpClient: &http.Client{
			Timeout: defaultTimeout,
		},
	}
	for _, opt := range opts {
		opt(c)
	}
	if c.apiKey == "" {
		return nil, fmt.Errorf("请提供 API Key 或设置 COCOMAP_API_KEY")
	}
	c.Amap = &Amap{c: c}
	c.Tencent = &Tencent{c: c}
	c.Baidu = &Baidu{c: c}
	return c, nil
}

func errPostBodyParam() error {
	return fmt.Errorf("POST 必须提供 postBodyParam（与 services.*.json 一致）")
}

func (c *Client) getBinaryProvider(ctx context.Context, path string, params map[string]string, provider string) (*BinaryResponse, error) {
	resp, body, err := c.send(ctx, http.MethodGet, path, params, "", provider)
	if err != nil {
		return nil, err
	}
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		raw := map[string]any{}
		_ = json.Unmarshal(body, &raw)
		return nil, apiError(raw, resp.StatusCode, "HTTP "+resp.Status)
	}
	if resp.Header.Get("X-Cocomap-Ok") != "1" {
		return nil, &CocomapError{Message: "网关未标记 binary 成功（缺少 X-Cocomap-Ok）", StatusCode: resp.StatusCode}
	}
	contentType := strings.ToLower(strings.TrimSpace(strings.Split(resp.Header.Get("Content-Type"), ";")[0]))
	if !strings.HasPrefix(contentType, "image/") {
		return nil, &CocomapError{Message: "binary 成功响应缺少 image/* Content-Type", StatusCode: resp.StatusCode}
	}
	if len(body) == 0 {
		return nil, &CocomapError{Message: "binary 成功但无字节流", StatusCode: resp.StatusCode}
	}
	return &BinaryResponse{OK: true, ContentType: contentType, Bytes: body}, nil
}

func (c *Client) requestJSON(ctx context.Context, method, path string, params map[string]string, postBodyParam, provider string) (*Response, error) {
	resp, body, err := c.send(ctx, method, path, params, postBodyParam, provider)
	if err != nil {
		return nil, err
	}
	raw := map[string]any{}
	if len(body) == 0 {
		return nil, fmt.Errorf("空响应体")
	}
	if err := json.Unmarshal(body, &raw); err != nil {
		return nil, fmt.Errorf("响应不是合法 JSON: %w", err)
	}
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return nil, apiError(raw, resp.StatusCode, "HTTP "+resp.Status)
	}
	ok, _ := raw["ok"].(bool)
	if !ok {
		return nil, apiError(raw, resp.StatusCode, "API 调用失败")
	}
	return newResponse(raw), nil
}

func (c *Client) send(ctx context.Context, method, path string, params map[string]string, postBodyParam, provider string) (*http.Response, []byte, error) {
	query := url.Values{}
	var bodyReader io.Reader
	for key, value := range params {
		if postBodyParam != "" && key == postBodyParam {
			continue
		}
		if value != "" {
			query.Set(key, value)
		}
	}
	if method == http.MethodPost {
		raw, ok := params[postBodyParam]
		if !ok || strings.TrimSpace(raw) == "" {
			return nil, nil, fmt.Errorf("POST body 参数 %s 缺失", postBodyParam)
		}
		trimmed := strings.TrimSpace(raw)
		if !json.Valid([]byte(trimmed)) {
			return nil, nil, fmt.Errorf("POST body 参数 %s 不是合法 JSON", postBodyParam)
		}
		bodyReader = bytes.NewReader([]byte(trimmed))
	}

	reqURL := c.baseURL + path
	if encoded := query.Encode(); encoded != "" {
		reqURL += "?" + encoded
	}
	req, err := http.NewRequestWithContext(ctx, method, reqURL, bodyReader)
	if err != nil {
		return nil, nil, err
	}
	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Accept", "application/json")
	req.Header.Set("User-Agent", c.userAgent+" provider/"+provider)
	req.Header.Set(ProviderHeader, provider)
	if method == http.MethodPost {
		req.Header.Set("Content-Type", "application/json;charset=UTF-8")
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, nil, &CocomapError{Message: err.Error()}
	}
	defer resp.Body.Close()
	body, err := io.ReadAll(resp.Body)
	if err != nil {
		return nil, nil, err
	}
	return resp, body, nil
}

func apiError(raw map[string]any, status int, fallback string) *CocomapError {
	msg, _ := raw["message"].(string)
	if msg == "" {
		msg = fallback
	}
	code, _ := raw["error"].(string)
	meta, _ := raw["meta"].(map[string]any)
	return &CocomapError{
		Message:    msg,
		ErrorCode:  code,
		Meta:       meta,
		StatusCode: status,
	}
}

func envOr(key, fallback string) string {
	if value := os.Getenv(key); value != "" {
		return value
	}
	return fallback
}
