# Sync from main platform

本仓是 **CocoMap 官方 SDK 引流镜像**，源码以主平台仓库 `cocomap/sdk/*` 为准。

## 手动同步

```bash
SRC=/path/to/cocomap
DST=/path/to/cocomap-sdk

rsync -a --delete \
  --exclude node_modules --exclude __pycache__ --exclude .pytest_cache \
  --exclude '*.egg-info' --exclude .venv --exclude target --exclude .idea \
  "$SRC/sdk/javascript/" "$DST/javascript/"
rsync -a --delete \
  --exclude __pycache__ --exclude .pytest_cache --exclude '*.egg-info' --exclude .venv \
  "$SRC/sdk/python/" "$DST/python/"
rsync -a --delete --exclude target --exclude .idea \
  "$SRC/sdk/java/" "$DST/java/"
rsync -a --delete "$SRC/sdk/go/" "$DST/go/"

# 公开仓 Go module 路径
sed -i '' 's|module github.com/cocomap/cocomap-go|module github.com/COCOSTEAM/cocomap-sdk/go|' "$DST/go/go.mod"

cp "$SRC/docs/图片/readme/"*.webp "$DST/docs/images/"
```

同步后检查：无 `.env`、无真实 `sk_coco_` / 上游 Key、README 截图仍在。

## 版本

SDK 包版本跟随主平台 `sdk/*/package|pyproject|pom|go`；当前引流仓基线 **v2.0.0**。
