# CocoMap SDK

> **Official Key 配额不够 · 多厂接口各搞一套 · 自建代理又难又贵？**  
> 把 Host 换成 CocoMap，路径不变，立刻可用。

```bash
# 高德路径原样保留，只换 Host + Bearer
curl -sS 'https://map.culture09.xyz/v3/place/text?keywords=天河公园&city=广州' \
  -H 'Authorization: Bearer sk_coco_YOUR_KEY'
```

🌐 **官网 / 控制台 / 文档试调** → [https://map.culture09.xyz](https://map.culture09.xyz)

[![Website](https://img.shields.io/badge/website-map.culture09.xyz-0ea5e9?logo=googlechrome&logoColor=white)](https://map.culture09.xyz)
[![JavaScript](https://img.shields.io/badge/JS-@cocomap%2Fmap-F7DF1E?logo=javascript&logoColor=black)](./javascript)
[![Python](https://img.shields.io/badge/Python-cocomap-3776AB?logo=python&logoColor=white)](./python)
[![Java](https://img.shields.io/badge/Java-com.cocomap-007396?logo=openjdk&logoColor=white)](./java)
[![Go](https://img.shields.io/badge/Go-cocomap--sdk%2Fgo-00ADD8?logo=go&logoColor=white)](./go)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](./LICENSE)
[![Amap](https://img.shields.io/badge/Amap-compatible-blue)](https://map.culture09.xyz)
[![Tencent](https://img.shields.io/badge/Tencent%20Map-compatible-00A4FF)](https://map.culture09.xyz)
[![Baidu](https://img.shields.io/badge/Baidu%20Map-compatible-2932E1)](https://map.culture09.xyz)

<p align="center">
  <img src="./docs/images/01-docs.webp" alt="CocoMap API Docs" width="860" />
</p>

---

## Why CocoMap

| 痛点 | CocoMap |
|------|---------|
| 官方 Key 日配额打满 | 额度池 + 控制台一眼看清 |
| 高德 / 腾讯 / 百度 SDK 各写一套 | 一个 Client，三厂命名空间 |
| 自建转发还要养 Key、防封、对账 | 开箱即用，路径兼容官方 |
| Agent / 脚本要稳定 LBS | Bearer + curl / SDK 都能打 |

一行 Host 替换就能跑；需要类型安全再上 SDK。

---

## Install

| Language | Install |
|----------|---------|
| **JavaScript** | `npm i @cocomap/map` · 或 `npm i ./javascript` |
| **Python** | `pip install -e ./python` |
| **Java** | `cd java && mvn -q install` → `com.cocomap:cocomap:2.0.0` |
| **Go** | `go get github.com/COCOSTEAM/cocomap-sdk/go@latest` |

默认 API：`https://map.culture09.xyz` · Key 在[控制台](https://map.culture09.xyz)免费领取试用额度。

---

## Quick start

### JavaScript

```js
import { CocomapClient } from "@cocomap/map";

const client = new CocomapClient({
  apiKey: process.env.COCOMAP_API_KEY,
  baseUrl: "https://map.culture09.xyz",
});

const r = await client.amap.placeText({ keywords: "天河公园", city: "广州" });
console.log(r.data);
```

### Python

```python
from cocomap import CocomapClient

client = CocomapClient(api_key="sk_coco_YOUR_KEY")
print(client.amap.place_text(keywords="天河公园", city="广州").data)
```

### Java

```java
CocomapClient client = CocomapClient.builder()
    .apiKey("sk_coco_YOUR_KEY")
    .build();
System.out.println(client.getAmap().placeText(
    Map.of("keywords", "天河公园", "city", "广州")).getData());
```

### Go

```go
client, _ := cocomap.New(cocomap.WithAPIKey("sk_coco_YOUR_KEY"))
resp, _ := client.Amap.PlaceText(ctx, map[string]string{
    "keywords": "天河公园", "city": "广州",
})
fmt.Println(resp.Data)
```

三厂命名空间：`client.amap` / `client.tencent` / `client.baidu`（Java：`getAmap()` …；Go：`Amap` …）。  
每请求自动带 `X-Cocomap-Provider`；响应透传上游字段。

---

## Product preview

| Docs | Console |
|:---:|:---:|
| <img src="./docs/images/01-docs.webp" width="420" alt="API docs" /> | <img src="./docs/images/03-console.webp" width="420" alt="Console" /> |

| API Keys | Login |
|:---:|:---:|
| <img src="./docs/images/04-console-keys.webp" width="420" alt="API Keys" /> | <img src="./docs/images/02-login.webp" width="420" alt="Login" /> |

<details>
<summary>More screenshots</summary>

<p align="center">
  <img src="./docs/images/08-docs-dark.webp" alt="Dark docs" width="820" /><br/>
  <img src="./docs/images/05-admin.webp" alt="Admin" width="820" />
</p>

</details>

---

## Host swap（无 SDK）

已有高德 HTTP 调用？只改两处：

```diff
- https://restapi.amap.com/v3/place/text?...
+ https://map.culture09.xyz/v3/place/text?...

- key=你的高德Key
+ Authorization: Bearer sk_coco_YOUR_KEY
```

极简说明仓：[amap-host-swap-demo](https://github.com/COCOSTEAM/amap-host-swap-demo)

腾讯 / 百度同样：路径跟官方，Host 换成对应 CocoMap 入口，见[官网文档](https://map.culture09.xyz)。

---

## Repo layout

```text
javascript/   @cocomap/map
python/       cocomap
java/         com.cocomap:cocomap
go/           github.com/COCOSTEAM/cocomap-sdk/go
docs/images/  product screenshots
```

源码与主平台同步；细节见 [SYNC.md](./SYNC.md)。

---

## Links

- 🌐 Website: [map.culture09.xyz](https://map.culture09.xyz)
- 🔁 Host-swap demo: [amap-host-swap-demo](https://github.com/COCOSTEAM/amap-host-swap-demo)
- 📦 This SDK: [cocomap-sdk](https://github.com/COCOSTEAM/cocomap-sdk)

MIT · © COCOSTEAM
