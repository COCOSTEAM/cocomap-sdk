"""GENERATED from services.tencent.json — do not edit."""
from __future__ import annotations

from typing import Any

from cocomap.client import CocomapBinaryResponse, CocomapResponse, ProviderClient


class TencentClient(ProviderClient):
    """tencent 厂客户端（请求头 X-Cocomap-Provider=tencent）。"""

    def __init__(self, root: Any):
        super().__init__(root, provider="tencent")

    def geocoder(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地址解析 / 逆地址解析 (GET /ws/geocoder/v1/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/geocoder/v1/", merged)

    def place_search(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点搜索 (GET /ws/place/v1/search; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/place/v1/search", merged)

    def place_suggestion(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """关键词输入提示 (GET /ws/place/v1/suggestion; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/place/v1/suggestion", merged)

    def place_explore(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """周边推荐 (GET /ws/place/v1/explore; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/place/v1/explore", merged)

    def place_detail(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点详情 (GET /ws/place/v1/detail; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/place/v1/detail", merged)

    def place_search_polygon(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """多边形范围搜索 (GET /ws/place/v1/search_by_polygon; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/place/v1/search_by_polygon", merged)

    def district_list(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """行政区划列表 (GET /ws/district/v1/list; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/district/v1/list", merged)

    def district_children(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """行政区划子级 (GET /ws/district/v1/getchildren; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/district/v1/getchildren", merged)

    def district_search(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """行政区划搜索 (GET /ws/district/v1/search; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/district/v1/search", merged)

    def direction_driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """驾车路线规划 (GET /ws/direction/v1/driving/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/direction/v1/driving/", merged)

    def direction_walking(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """步行路线规划 (GET /ws/direction/v1/walking/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/direction/v1/walking/", merged)

    def direction_bicycling(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """骑行路线规划 (GET /ws/direction/v1/bicycling/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/direction/v1/bicycling/", merged)

    def direction_ebicycling(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """电动自行车路线规划 (GET /ws/direction/v1/ebicycling/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/direction/v1/ebicycling/", merged)

    def direction_transit(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交路线规划 (GET /ws/direction/v1/transit/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/direction/v1/transit/", merged)

    def distance_matrix(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """距离矩阵 (GET /ws/distance/v1/matrix; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/distance/v1/matrix", merged)

    def location_ip(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """IP 定位 (GET /ws/location/v1/ip; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/location/v1/ip", merged)

    def coord_translate(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """坐标转换 (GET /ws/coord/v1/translate; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/coord/v1/translate", merged)

    def weather(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """天气查询 (GET /ws/weather/v1/; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/ws/weather/v1/", merged)

