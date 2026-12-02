# @cocomap/map

CocoMap Open API JavaScript SDK v2（Node 18+ / 现代浏览器）。厂命名空间：`client.amap` / `client.tencent` / `client.baidu`。

默认 API 地址：`https://map.culture09.xyz`（本地开发可改为 `http://127.0.0.1:8788`）。

## 安装

```bash
pnpm add @cocomap/map
# 或本地：pnpm add ./sdk/javascript
```

## 快速开始

```javascript
import { CocomapClient } from "@cocomap/map";

const client = new CocomapClient({
  apiKey: "sk_coco_你的Key",
  baseUrl: "https://map.culture09.xyz",
});

const result = await client.amap.placeText({ keywords: "天河公园", city: "广州" });
console.log(result.data);
```

## 厂命名空间

每个厂客户端自动带 `X-Cocomap-Provider`，并暴露：

- typed 方法（由 `services.{provider}.json` 生成，如 `placeText`、`geocodeGeo`）
- raw：`get` / `post(path, params, postBodyParam)` / `getBinary`

```javascript
await client.tencent.get("/ws/geocoder/v1/", { address: "广州" });
await client.baidu.get("/place/v2/search", { query: "公园" });
```

## 测试

```bash
cd sdk/javascript && node --test test/*.test.js
```
