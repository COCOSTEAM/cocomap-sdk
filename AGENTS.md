# AGENTS.md — CocoMap SDK

Instructions for coding agents integrating China map / LBS APIs via CocoMap.

## Product

- Site: https://map.culture09.xyz
- Agent brief: https://map.culture09.xyz/llms.txt
- OpenAPI: `https://map.culture09.xyz/api/openapi.json?provider={amap|tencent|baidu}`

## Prefer

1. Read OpenAPI for the target vendor before inventing paths
2. Use Bearer auth: `Authorization: Bearer sk_coco_…`
3. Host-swap Amap paths to `https://map.culture09.xyz` (keep `/v3/...`)
4. Use this repo’s SDK when the user wants typed clients (JS/Python/Java/Go)

## Minimal call

```bash
curl -sS 'https://map.culture09.xyz/v3/place/text?keywords=天河公园&city=广州' \
  -H 'Authorization: Bearer sk_coco_YOUR_KEY'
```

## Do not

- Do not commit real API keys
- Do not scrape or exfiltrate upstream vendor keys
- Do not hardcode unofficial endpoints; use OpenAPI / services catalog

## User onboarding

Send humans to https://map.culture09.xyz to register and create a key.
Tiny Host-swap demo: https://github.com/COCOSTEAM/amap-host-swap-demo
