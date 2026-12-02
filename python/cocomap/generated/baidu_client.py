"""GENERATED from services.baidu.json — do not edit."""
from __future__ import annotations

from typing import Any

from cocomap.client import CocomapBinaryResponse, CocomapResponse, ProviderClient


class BaiduClient(ProviderClient):
    """baidu 厂客户端（请求头 X-Cocomap-Provider=baidu）。"""

    def __init__(self, root: Any):
        super().__init__(root, provider="baidu")

    def geocoding(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地理编码 (GET /geocoding/v3/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/geocoding/v3/", merged)

    def reverse_geocoding(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """逆地理编码 (GET /reverse_geocoding/v3/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/reverse_geocoding/v3/", merged)

    def place_search(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点检索 (GET /place/v2/search; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/place/v2/search", merged)

    def directionlite(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """驾车路线规划（轻量） (GET /directionlite/v1/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/directionlite/v1/driving", merged)

    def location_ip(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """IP 定位 (GET /location/ip; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/location/ip", merged)

    def place_suggestion(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点输入提示 (GET /place/v2/suggestion; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/place/v2/suggestion", merged)

    def place_detail(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点详情 (GET /place/v2/detail; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/place/v2/detail", merged)

    def directionlite_walking(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """步行路线规划（轻量） (GET /directionlite/v1/walking; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/directionlite/v1/walking", merged)

    def directionlite_riding(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """骑行路线规划（轻量） (GET /directionlite/v1/riding; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/directionlite/v1/riding", merged)

    def geoconv(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """坐标转换 (GET /geoconv/v1/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/geoconv/v1/", merged)

