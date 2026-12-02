"""CocomapClient 单元测试（SDK v2 厂命名空间）。"""

import json
from unittest.mock import patch

import pytest

from cocomap import CocomapClient, CocomapError, CocomapHttpError


@pytest.fixture
def client():
    return CocomapClient(api_key="sk_coco_test", base_url="https://example.test")


def _provider_from_request(req) -> str | None:
    for key, value in req.header_items():
        if key.lower() == "x-cocomap-provider":
            return value
    return None


def _mock_urlopen(payload, *, http_status=200):
    class FakeResponse:
        status = http_status
        headers = {"Content-Type": "application/json"}

        def __enter__(self):
            return self

        def __exit__(self, *args):
            return False

        def read(self):
            return json.dumps(payload).encode("utf-8")

    return FakeResponse()


def test_amap_get_success(client):
    payload = {"ok": True, "data": {"status": "1"}}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)) as mocked:
        result = client.amap.get("/v3/place/text", keywords="公园")
    assert result.ok is True
    assert result.data["status"] == "1"
    assert _provider_from_request(mocked.call_args.args[0]) == "amap"


def test_place_text_typed(client):
    payload = {"ok": True, "data": {"status": "1"}}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)):
        result = client.amap.place_text(keywords="公园")
    assert result.ok is True


def test_amap_business_error(client):
    payload = {"ok": False, "error": "QUOTA_EXHAUSTED", "message": "额度不足"}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)):
        with pytest.raises(CocomapError) as exc:
            client.amap.get("/v3/place/text")
    assert exc.value.error == "QUOTA_EXHAUSTED"


def test_missing_api_key():
    with pytest.raises(ValueError):
        CocomapClient(api_key="")


def test_http_error(client):
    from urllib.error import HTTPError
    from io import BytesIO

    body = json.dumps({"ok": False, "error": "INVALID_API_KEY", "message": "无效"}).encode()
    err = HTTPError("https://example.test", 401, "Unauthorized", {}, BytesIO(body))
    with patch("cocomap.client.urlopen", side_effect=err):
        with pytest.raises(CocomapHttpError) as exc:
            client.amap.get("/v3/place/text")
    assert exc.value.status_code == 401


def test_amap_post_success(client):
    payload = {"ok": True, "data": {"errcode": 0}}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)) as mocked:
        result = client.amap.post(
            "/v4/grasproad/driving",
            {"points": '[{"x":1,"y":2}]'},
            post_body_param="points",
        )
    assert result.ok is True
    req = mocked.call_args.args[0]
    assert req.get_method() == "POST"
    assert req.data == b'[{"x":1,"y":2}]'
    assert _provider_from_request(req) == "amap"


def test_typed_grasp_driving_uses_post(client):
    payload = {"ok": True, "data": {"errcode": 0}}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)) as mocked:
        result = client.amap.grasp_driving(points='[{"x":1,"y":2}]')
    assert result.ok is True
    assert mocked.call_args.args[0].get_method() == "POST"


def test_get_binary_success(client):
    class FakeBinary:
        status = 200
        headers = {"Content-Type": "image/png", "X-Cocomap-Ok": "1"}

        def __enter__(self):
            return self

        def __exit__(self, *args):
            return False

        def read(self):
            return b"\x89PNG"

    with patch("cocomap.client.urlopen", return_value=FakeBinary()):
        result = client.amap.get_binary("/v3/staticmap", location="1,2")
    assert result.ok is True
    assert result.content_type == "image/png"
    assert result.content == b"\x89PNG"


def test_tencent_baidu_provider_headers(client):
    payload = {"ok": True, "data": {}}
    with patch("cocomap.client.urlopen", return_value=_mock_urlopen(payload)) as mocked:
        client.tencent.get("/ws/geocoder/v1/", address="广州")
        assert _provider_from_request(mocked.call_args.args[0]) == "tencent"
        client.baidu.get("/place/v2/search", query="公园")
        assert _provider_from_request(mocked.call_args.args[0]) == "baidu"
