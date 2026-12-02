# cocomap Python SDK

可可地图 Open API 官方 Python 客户端 **v2**（厂命名空间：`client.amap` / `.tencent` / `.baidu`）。

默认 API 地址：`https://map.culture09.xyz`（本地开发可改为 `http://127.0.0.1:8788`）。

## 安装

```bash
pip install -e sdk/python
# 或发布后：pip install cocomap
```

## 快速开始

```python
from cocomap import CocomapClient

client = CocomapClient(
    api_key="sk_coco_你的Key",
    base_url="https://map.culture09.xyz",
)

result = client.amap.place_text(keywords="天河公园", city="广州")
print(result.data)

# 或 raw
result = client.amap.get("/v3/place/text", keywords="天河公园", city="广州")
```

## 环境变量

```bash
export COCOMAP_API_KEY=sk_coco_xxx
export COCOMAP_BASE_URL=https://map.culture09.xyz
```

## 错误处理

```python
from cocomap import CocomapClient, CocomapError, CocomapHttpError

try:
    client.amap.get("/v3/place/text", keywords="test")
except CocomapHttpError as exc:
    print(exc.status_code, exc.error, exc.meta)
except CocomapError as exc:
    print(exc.error, str(exc))
```
