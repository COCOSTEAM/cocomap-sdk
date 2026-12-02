# cocomap-go

可可地图 Open API Go SDK **v2**。厂命名空间：`client.Amap` / `client.Tencent` / `client.Baidu`。

默认 API 地址：`https://map.culture09.xyz`（本地开发可改为 `http://127.0.0.1:8788`）。

## 安装

```bash
go get github.com/COCOSTEAM/cocomap-sdk/go@latest
```

本地开发：在本目录 `go test ./...`

## 快速开始

```go
package main

import (
    "context"
    "fmt"
    "log"

    cocomap "github.com/COCOSTEAM/cocomap-sdk/go"
)

func main() {
    client, err := cocomap.New(
        cocomap.WithAPIKey("sk_coco_你的Key"),
        cocomap.WithBaseURL("https://map.culture09.xyz"),
    )
    if err != nil {
        log.Fatal(err)
    }

    resp, err := client.Amap.PlaceText(context.Background(), map[string]string{
        "keywords": "天河公园",
        "city":     "广州",
    })
    if err != nil {
        log.Fatal(err)
    }
    fmt.Println(resp.Data)
}
```

## Typed 方法

各厂 `services.*.json` 已启用接口均有对应方法（如 `Amap.PlaceText`、`Amap.GeocodeGeo`）；raw 为 `Get` / `Post` / `GetBinary`，自动带 `X-Cocomap-Provider`。
