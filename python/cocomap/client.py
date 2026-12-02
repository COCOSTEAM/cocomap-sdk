"""可可地图 HTTP 客户端（SDK v2：厂命名空间）。"""

from __future__ import annotations

import json
import os
from typing import Any, Mapping
from urllib.error import HTTPError, URLError
from urllib.parse import urlencode
from urllib.request import Request, urlopen

from cocomap.exceptions import CocomapError, CocomapHttpError

DEFAULT_BASE_URL = "https://map.culture09.xyz"
DEFAULT_TIMEOUT = 20.0
SDK_VERSION = "2.0.0"
PROVIDER_HEADER = "X-Cocomap-Provider"


class CocomapResponse:
    """开放 API JSON 成功响应。"""

    __slots__ = ("ok", "data", "raw")

    def __init__(self, payload: Mapping[str, Any]):
        self.ok = bool(payload.get("ok"))
        self.data = payload.get("data")
        self.raw = dict(payload)

    def __repr__(self) -> str:
        return f"CocomapResponse(ok={self.ok!r})"


class CocomapBinaryResponse:
    """binary 成功响应（静态图等）。"""

    __slots__ = ("ok", "content_type", "content", "size")

    def __init__(self, *, content_type: str, content: bytes):
        self.ok = True
        self.content_type = content_type
        self.content = content
        self.size = len(content)

    def __repr__(self) -> str:
        return f"CocomapBinaryResponse(content_type={self.content_type!r}, size={self.size})"


class ProviderClient:
    """厂作用域客户端：固定 Provider 头。"""

    def __init__(self, root: CocomapClient, *, provider: str):
        self._root = root
        self.provider = provider

    def get(self, path: str, params: Mapping[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        merged = _merge_params(params, kwargs)
        return self._root._request_json("GET", path, merged, provider=self.provider)

    def post(
        self,
        path: str,
        params: Mapping[str, Any] | None = None,
        *,
        post_body_param: str,
        **kwargs: Any,
    ) -> CocomapResponse:
        if not post_body_param or not str(post_body_param).strip():
            raise ValueError("POST 必须提供 post_body_param（与 services.*.json 一致）")
        merged = _merge_params(params, kwargs)
        return self._root._request_json(
            "POST",
            path,
            merged,
            post_body_param=str(post_body_param).strip(),
            provider=self.provider,
        )

    def get_binary(
        self, path: str, params: Mapping[str, Any] | None = None, **kwargs: Any
    ) -> CocomapBinaryResponse:
        merged = _merge_params(params, kwargs)
        return self._root._request_binary(path, merged, provider=self.provider)


class CocomapClient:
    """可可地图 Open API 客户端（v2：.amap / .tencent / .baidu）。"""

    def __init__(
        self,
        api_key: str | None = None,
        *,
        base_url: str | None = None,
        timeout: float = DEFAULT_TIMEOUT,
        user_agent: str | None = None,
    ):
        self.api_key = api_key or os.getenv("COCOMAP_API_KEY", "")
        self.base_url = (base_url or os.getenv("COCOMAP_BASE_URL") or DEFAULT_BASE_URL).rstrip("/")
        self.timeout = timeout
        self.user_agent = user_agent or f"cocomap-python/{SDK_VERSION}"

        if not self.api_key:
            raise ValueError("请提供 api_key 或设置环境变量 COCOMAP_API_KEY")

        from cocomap.generated.amap_client import AmapClient
        from cocomap.generated.baidu_client import BaiduClient
        from cocomap.generated.tencent_client import TencentClient

        self.amap = AmapClient(self)
        self.tencent = TencentClient(self)
        self.baidu = BaiduClient(self)

    def _request_binary(self, path: str, params: dict[str, Any], *, provider: str) -> CocomapBinaryResponse:
        status, headers, body = self._send("GET", path, params, provider=provider)
        if status < 200 or status >= 300:
            payload = _parse_json(body.decode("utf-8", errors="replace"))
            raise CocomapHttpError(
                payload.get("message") or f"HTTP {status}",
                error=payload.get("error"),
                meta=payload.get("meta"),
                status_code=status,
            )
        if headers.get("X-Cocomap-Ok") != "1" and headers.get("x-cocomap-ok") != "1":
            raise CocomapError("网关未标记 binary 成功（缺少 X-Cocomap-Ok）", status_code=status)
        content_type = (headers.get("Content-Type") or headers.get("content-type") or "").split(";")[0].strip().lower()
        if not content_type.startswith("image/"):
            raise CocomapError("binary 成功响应缺少 image/* Content-Type", status_code=status)
        if not body:
            raise CocomapError("binary 成功但无字节流", status_code=status)
        return CocomapBinaryResponse(content_type=content_type, content=body)

    def _request_json(
        self,
        method: str,
        path: str,
        params: dict[str, Any],
        *,
        post_body_param: str | None = None,
        provider: str,
    ) -> CocomapResponse:
        status, _headers, raw = self._send(
            method, path, params, post_body_param=post_body_param, provider=provider
        )
        body = raw.decode("utf-8")
        payload = _parse_json(body)
        if status < 200 or status >= 300:
            raise CocomapHttpError(
                payload.get("message") or f"HTTP {status}",
                error=payload.get("error"),
                meta=payload.get("meta"),
                status_code=status,
            )
        if not payload.get("ok"):
            raise CocomapError(
                payload.get("message") or "API 调用失败",
                error=payload.get("error"),
                meta=payload.get("meta"),
                status_code=status,
            )
        return CocomapResponse(payload)

    def _send(
        self,
        method: str,
        path: str,
        params: dict[str, Any],
        *,
        post_body_param: str | None = None,
        provider: str,
    ) -> tuple[int, dict[str, str], bytes]:
        query = dict(params)
        data: bytes | None = None
        headers = {
            "Authorization": f"Bearer {self.api_key}",
            "Accept": "application/json",
            "User-Agent": f"{self.user_agent} provider/{provider}",
            PROVIDER_HEADER: provider,
        }
        if method == "POST":
            if not post_body_param:
                raise ValueError("POST 缺 post_body_param")
            data = _serialize_post_body(query.pop(post_body_param, None), post_body_param).encode("utf-8")
            headers["Content-Type"] = "application/json;charset=UTF-8"

        filtered = {k: v for k, v in query.items() if v is not None and v != ""}
        url = f"{self.base_url}{path}"
        if filtered:
            url = f"{url}?{urlencode(filtered, doseq=True)}"

        request = Request(url, data=data, headers=headers, method=method)
        try:
            with urlopen(request, timeout=self.timeout) as response:
                body = response.read()
                status = int(response.status)
                hdrs = dict(getattr(response, "headers", {}) or {})
                return status, hdrs, body
        except HTTPError as exc:
            body = exc.read()
            status = int(exc.code)
            hdrs = dict(exc.headers.items()) if exc.headers else {}
            return status, hdrs, body
        except URLError as exc:
            raise CocomapHttpError(str(exc.reason or exc), status_code=None) from exc


def _merge_params(params: Mapping[str, Any] | None, kwargs: Mapping[str, Any]) -> dict[str, Any]:
    merged: dict[str, Any] = {}
    if params:
        merged.update(params)
    merged.update(kwargs)
    return merged


def _serialize_post_body(raw: Any, param_name: str) -> str:
    if raw is None or raw == "":
        raise ValueError(f"POST body 参数 {param_name} 缺失")
    if isinstance(raw, str):
        trimmed = raw.strip()
        json.loads(trimmed)
        return trimmed
    return json.dumps(raw, ensure_ascii=False, separators=(",", ":"))


def _parse_json(body: str) -> dict[str, Any]:
    if not body:
        raise CocomapError("空响应体")
    try:
        parsed = json.loads(body)
    except json.JSONDecodeError as err:
        raise CocomapError(f"响应不是合法 JSON: {err}") from err
    if not isinstance(parsed, dict):
        raise CocomapError("响应必须是 JSON 对象")
    return parsed
