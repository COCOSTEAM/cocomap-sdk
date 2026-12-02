"""SDK 异常定义。"""


class CocomapError(Exception):
    """业务或解析错误（响应体 ok=false）。"""

    def __init__(self, message, *, error=None, meta=None, status_code=None):
        super().__init__(message)
        self.error = error
        self.meta = meta
        self.status_code = status_code


class CocomapHttpError(CocomapError):
    """HTTP 层错误（非 2xx 或网络失败）。"""
