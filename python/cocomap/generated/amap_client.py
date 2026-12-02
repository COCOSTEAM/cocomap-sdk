"""GENERATED from services.amap.json — do not edit."""
from __future__ import annotations

from typing import Any

from cocomap.client import CocomapBinaryResponse, CocomapResponse, ProviderClient


class AmapClient(ProviderClient):
    """amap 厂客户端（请求头 X-Cocomap-Provider=amap）。"""

    def __init__(self, root: Any):
        super().__init__(root, provider="amap")

    def place_text(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点关键字搜索 (GET /v3/place/text; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/place/text", merged)

    def place_around(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点周边搜索 (GET /v3/place/around; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/place/around", merged)

    def place_polygon(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点多边形搜索 (GET /v3/place/polygon; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/place/polygon", merged)

    def place_detail(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点详情查询 (GET /v3/place/detail; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/place/detail", merged)

    def input_tips(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """输入提示查询 (GET /v3/assistant/inputtips; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/assistant/inputtips", merged)

    def geocode_geo(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地理编码 (GET /v3/geocode/geo; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/geocode/geo", merged)

    def geocode_regeo(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """逆地理编码 (GET /v3/geocode/regeo; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/geocode/regeo", merged)

    def coordinate_convert(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """坐标转换 (GET /v3/assistant/coordinate/convert; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/assistant/coordinate/convert", merged)

    def district(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """行政区划与边界轮廓 (GET /v3/config/district; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/config/district", merged)

    def ip(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """IP 定位查询 (GET /v3/ip; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/ip", merged)

    def distance(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """距离测量 (GET /v3/distance; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/distance", merged)

    def driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """驾车路线规划 (GET /v3/direction/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/direction/driving", merged)

    def bicycling(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """骑行路线规划 (GET /v4/direction/bicycling; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v4/direction/bicycling", merged)

    def walking(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """步行路线规划 (GET /v3/direction/walking; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/direction/walking", merged)

    def transit(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交换乘路线规划 (GET /v3/direction/transit/integrated; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/direction/transit/integrated", merged)

    def electrobike(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """电动车路线规划 (GET /v5/direction/electrobike; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/direction/electrobike", merged)

    def weather(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """天气查询 (GET /v3/weather/weatherInfo; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/weather/weatherInfo", merged)

    def traffic_circle(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """圆形区域路况查询 (GET /v3/traffic/status/circle; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/traffic/status/circle", merged)

    def traffic_rectangle(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """矩形区域路况查询 (GET /v3/traffic/status/rectangle; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/traffic/status/rectangle", merged)

    def bus_stopid(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交站 ID 查询 (GET /v3/bus/stopid; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/bus/stopid", merged)

    def bus_stopname(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交站名称查询 (GET /v3/bus/stopname; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/bus/stopname", merged)

    def bus_lineid(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交线路 ID 查询 (GET /v3/bus/lineid; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/bus/lineid", merged)

    def bus_linename(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交线路名称查询 (GET /v3/bus/linename; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/bus/linename", merged)

    def aoi_polyline(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """AOI边界轮廓查询 (GET /v5/aoi/polyline; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/aoi/polyline", merged)

    def traffic_road(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """指定道路路况查询 (GET /v3/traffic/status/road; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/traffic/status/road", merged)

    def v5_driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """驾车路线规划2.0 (GET /v5/direction/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/direction/driving", merged)

    def v5_walking(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """步行路线规划2.0 (GET /v5/direction/walking; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/direction/walking", merged)

    def v5_bicycling(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """骑行路线规划2.0 (GET /v5/direction/bicycling; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/direction/bicycling", merged)

    def v5_transit(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """公交换乘路线规划2.0 (GET /v5/direction/transit/integrated; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/direction/transit/integrated", merged)

    def v5_place_text(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点关键字搜索2.0 (GET /v5/place/text; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/place/text", merged)

    def v5_place_around(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点周边搜索2.0 (GET /v5/place/around; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/place/around", merged)

    def v5_place_polygon(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点多边形搜索2.0 (GET /v5/place/polygon; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/place/polygon", merged)

    def v5_place_detail(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """地点详情查询2.0 (GET /v5/place/detail; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v5/place/detail", merged)

    def logistics_driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """物流驾车路径规划 (GET /v3/logistics/direction/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v3/logistics/direction/driving", merged)

    def truck_direction(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """货车路径规划基础版 (GET /v4/direction/truck; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v4/direction/truck", merged)

    def truck_route(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """货车路径规划高级版 (GET /v1/logistics/transport/route/direction/truck; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v1/logistics/transport/route/direction/truck", merged)

    def grasp_driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """轨迹纠偏 (POST /v4/grasproad/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.post("/v4/grasproad/driving", merged, post_body_param="points")

    def etd_driving(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapResponse:
        """未来出行驾车 (GET /v4/etd/driving; responseKind=json)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get("/v4/etd/driving", merged)

    def staticmap(self, params: dict[str, Any] | None = None, **kwargs: Any) -> CocomapBinaryResponse:
        """静态地图 (GET /v3/staticmap; responseKind=binary)"""
        merged: dict[str, Any] = {}
        if params:
            merged.update(params)
        merged.update(kwargs)
        return self.get_binary("/v3/staticmap", merged)

