"""可可地图 Open API Python SDK（v2：厂命名空间）。"""

from cocomap.client import CocomapBinaryResponse, CocomapClient, CocomapResponse, PROVIDER_HEADER, SDK_VERSION
from cocomap.exceptions import CocomapError, CocomapHttpError

__all__ = [
    "CocomapClient",
    "CocomapResponse",
    "CocomapBinaryResponse",
    "CocomapError",
    "CocomapHttpError",
    "PROVIDER_HEADER",
    "SDK_VERSION",
]
__version__ = "2.0.0"
