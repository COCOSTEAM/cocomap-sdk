package cocomap

import (
	"context"
	"io"
	"net/http"
	"net/http/httptest"
	"testing"
)

func TestAmapGetSuccess(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Header.Get("Authorization") == "" {
			t.Fatal("missing auth")
		}
		if r.Header.Get(ProviderHeader) != "amap" {
			t.Fatalf("unexpected provider %q", r.Header.Get(ProviderHeader))
		}
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(`{"ok":true,"data":{"status":"1"}}`))
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}

	resp, err := client.Amap.Get(context.Background(), "/v3/place/text", map[string]string{"keywords": "公园"})
	if err != nil {
		t.Fatal(err)
	}
	if !resp.OK {
		t.Fatal("expected ok")
	}
	if resp.Data["status"] != "1" {
		t.Fatalf("unexpected data: %#v", resp.Data)
	}
}

func TestNewMissingAPIKey(t *testing.T) {
	t.Setenv("COCOMAP_API_KEY", "")
	if _, err := New(); err == nil {
		t.Fatal("expected error")
	}
}

func TestPlaceTextTypedMethod(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v3/place/text" {
			t.Fatalf("unexpected path %s", r.URL.Path)
		}
		if r.Header.Get(ProviderHeader) != "amap" {
			t.Fatalf("unexpected provider %q", r.Header.Get(ProviderHeader))
		}
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(`{"ok":true,"data":{}}`))
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	if _, err := client.Amap.PlaceText(context.Background(), map[string]string{"keywords": "test"}); err != nil {
		t.Fatal(err)
	}
}

func TestAmapPostSuccess(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Method != http.MethodPost {
			t.Fatalf("expected POST, got %s", r.Method)
		}
		if r.URL.Path != "/v4/grasproad/driving" {
			t.Fatalf("unexpected path %s", r.URL.Path)
		}
		body, _ := io.ReadAll(r.Body)
		if string(body) != `[{"x":1}]` {
			t.Fatalf("unexpected body %s", body)
		}
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(`{"ok":true,"data":{"errcode":0}}`))
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	resp, err := client.Amap.Post(context.Background(), "/v4/grasproad/driving", map[string]string{
		"points": `[{"x":1}]`,
	}, "points")
	if err != nil {
		t.Fatal(err)
	}
	if !resp.OK {
		t.Fatal("expected ok")
	}
}

func TestGraspDrivingTypedUsesPost(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Method != http.MethodPost {
			t.Fatalf("expected POST, got %s", r.Method)
		}
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(`{"ok":true,"data":{}}`))
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	if _, err := client.Amap.GraspDriving(context.Background(), map[string]string{"points": `[]`}); err != nil {
		t.Fatal(err)
	}
}

func TestGetBinarySuccess(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		w.Header().Set("Content-Type", "image/png")
		w.Header().Set("X-Cocomap-Ok", "1")
		_, _ = w.Write([]byte{0x89, 0x50, 0x4e, 0x47})
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	resp, err := client.Amap.GetBinary(context.Background(), "/v3/staticmap", map[string]string{"location": "1,2"})
	if err != nil {
		t.Fatal(err)
	}
	if resp.ContentType != "image/png" || len(resp.Bytes) != 4 {
		t.Fatalf("unexpected binary %#v", resp)
	}
}

func TestTencentBaiduProviderHeaders(t *testing.T) {
	seen := make([]string, 0, 2)
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		seen = append(seen, r.Header.Get(ProviderHeader))
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(`{"ok":true,"data":{}}`))
	}))
	defer server.Close()

	client, err := New(WithAPIKey("sk_coco_test"), WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	if _, err := client.Tencent.Get(context.Background(), "/ws/geocoder/v1/", map[string]string{"address": "广州"}); err != nil {
		t.Fatal(err)
	}
	if _, err := client.Baidu.Get(context.Background(), "/place/v2/search", map[string]string{"query": "公园"}); err != nil {
		t.Fatal(err)
	}
	if len(seen) != 2 || seen[0] != "tencent" || seen[1] != "baidu" {
		t.Fatalf("unexpected providers %#v", seen)
	}
}
