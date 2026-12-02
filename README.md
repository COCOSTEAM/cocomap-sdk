# CocoMap SDK

> Official map Key quota ran out? Tired of maintaining three vendor SDKs?  
> **Swap the Host. Keep the path. Ship today.**
>
> 官方 Key 配额不够？多厂 SDK 各写一套太累？  
> **只换 Host，路径不动，马上能用。**

```bash
curl -sS 'https://map.culture09.xyz/v3/place/text?keywords=天河公园&city=广州' \
  -H 'Authorization: Bearer sk_coco_YOUR_KEY'
```

[Website · 官网](https://map.culture09.xyz) · docs, console, try-it-out  
文档 / 控制台 / 在线试调都在上面。

[![Website](https://img.shields.io/badge/website-map.culture09.xyz-0ea5e9?logo=googlechrome&logoColor=white)](https://map.culture09.xyz)
[![JavaScript](https://img.shields.io/badge/JS-@cocomap%2Fmap-F7DF1E?logo=javascript&logoColor=black)](./javascript)
[![Python](https://img.shields.io/badge/Python-cocomap-3776AB?logo=python&logoColor=white)](./python)
[![Java](https://img.shields.io/badge/Java-com.cocomap-007396?logo=openjdk&logoColor=white)](./java)
[![Go](https://img.shields.io/badge/Go-cocomap--sdk%2Fgo-00ADD8?logo=go&logoColor=white)](./go)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](./LICENSE)
[![Amap](https://img.shields.io/badge/Amap%20%2F%20Gaode-compatible-blue)](https://map.culture09.xyz)
[![Tencent](https://img.shields.io/badge/Tencent%20Map-compatible-00A4FF)](https://map.culture09.xyz)
[![Baidu](https://img.shields.io/badge/Baidu%20Map-compatible-2932E1)](https://map.culture09.xyz)

<p align="center">
  <img src="./docs/images/01-docs.webp" alt="CocoMap API Docs" width="860" />
</p>

---

## Why CocoMap

| Pain | With CocoMap |
|------|----------------|
| Daily Key quota burns out | Shared pool + clear console usage |
| Amap / Tencent / Baidu each need their own client | One client, three namespaces |
| Self-hosting a proxy (keys, bans, billing) | Drop-in paths, ready to call |
| Agents & scripts need stable LBS | Plain Bearer + curl, or typed SDK |

Start with a Host swap; pick up the SDK when you want types.

**中文：** 配额打满、三厂各一套、自建代理又难又贵——换个 Host 就能跑；要类型安全再上 SDK。额度池、控制台、高德 / 腾讯 / 百度同一入口。

---

## Install

| Language | Command |
|----------|---------|
| **JavaScript** | `npm i @cocomap/map` or `npm i ./javascript` |
| **Python** | `pip install -e ./python` |
| **Java** | `cd java && mvn -q install` → `com.cocomap:cocomap:2.0.0` |
| **Go** | `go get github.com/COCOSTEAM/cocomap-sdk/go@latest` |

API base: `https://map.culture09.xyz`  
Grab a trial key in the [console](https://map.culture09.xyz)（控制台可领试用额度）.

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

Namespaces: `client.amap` / `client.tencent` / `client.baidu`  
(Java: `getAmap()` … · Go: `Amap` …).  
Every call sends `X-Cocomap-Provider`; response fields pass through from upstream.

三厂命名空间如上；响应透传上游字段，不强制统一 schema。

---

## Preview

| Docs | Console |
|:---:|:---:|
| <img src="./docs/images/01-docs.webp" width="420" alt="API docs" /> | <img src="./docs/images/03-console.webp" width="420" alt="Console" /> |

| API Keys | Login |
|:---:|:---:|
| <img src="./docs/images/04-console-keys.webp" width="420" alt="API Keys" /> | <img src="./docs/images/02-login.webp" width="420" alt="Login" /> |

<details>
<summary>More screenshots · 更多截图</summary>

<p align="center">
  <img src="./docs/images/08-docs-dark.webp" alt="Dark docs" width="820" /><br/>
  <img src="./docs/images/05-admin.webp" alt="Admin" width="820" />
</p>

</details>

---

## Host swap (no SDK)

Already on Amap HTTP? Change two lines:

```diff
- https://restapi.amap.com/v3/place/text?...
+ https://map.culture09.xyz/v3/place/text?...

- key=YOUR_AMAP_KEY
+ Authorization: Bearer sk_coco_YOUR_KEY
```

Tiny walkthrough: [amap-host-swap-demo](https://github.com/COCOSTEAM/amap-host-swap-demo)  
腾讯 / 百度同理：路径跟官方，Host 换成 CocoMap，详见[官网文档](https://map.culture09.xyz)。

---

## Layout

```text
javascript/   @cocomap/map
python/       cocomap
java/         com.cocomap:cocomap
go/           github.com/COCOSTEAM/cocomap-sdk/go
docs/images/  screenshots
```

Synced from the main platform — see [SYNC.md](./SYNC.md).

---

## Keywords

`amap` · `gaode` · `高德地图` · `baidu-map` · `tencent-map` · `geocoding` · `reverse-geocoding` · `poi` · `place-search` · `routing` · `directions` · `lbs` · `map-api` · `openapi` · `sdk`

---

## Links

- Website: [map.culture09.xyz](https://map.culture09.xyz)
- Agent brief: [llms.txt](https://map.culture09.xyz/llms.txt) · [AGENTS.md](./AGENTS.md)
- Host-swap demo: [amap-host-swap-demo](https://github.com/COCOSTEAM/amap-host-swap-demo)
- This repo: [cocomap-sdk](https://github.com/COCOSTEAM/cocomap-sdk)

MIT · © COCOSTEAM
