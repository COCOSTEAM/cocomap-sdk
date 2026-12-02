/**
 * @file provider-client.js
 * @description 厂作用域客户端：固定 X-Cocomap-Provider，提供 raw get/post/getBinary
 */
import { CocomapError, CocomapHttpError } from "./errors.js";
import { CocomapBinaryResponse, CocomapResponse, SDK_VERSION } from "./types.js";

export const PROVIDER_HEADER = "X-Cocomap-Provider";

export class ProviderClient {
  /**
   * @param {{
   *   apiKey: string,
   *   baseUrl: string,
   *   timeoutMs: number,
   *   fetchImpl: typeof fetch,
   *   provider: "amap"|"tencent"|"baidu",
   * }} opts
   */
  constructor(opts) {
    this.apiKey = opts.apiKey;
    this.baseUrl = opts.baseUrl;
    this.timeoutMs = opts.timeoutMs;
    this.fetchImpl = opts.fetchImpl;
    this.provider = opts.provider;
  }

  /** @param {string} path @param {Record<string, unknown>} [params] */
  async get(path, params = {}) {
    return this.#requestJson("GET", path, params);
  }

  /**
   * @param {string} path
   * @param {Record<string, unknown>} params
   * @param {string} postBodyParam
   */
  async post(path, params, postBodyParam) {
    if (!postBodyParam || String(postBodyParam).trim() === "") {
      throw new Error("POST 必须提供 postBodyParam（与 services.*.json 一致）");
    }
    return this.#requestJson("POST", path, params || {}, String(postBodyParam).trim());
  }

  /** @param {string} path @param {Record<string, unknown>} [params] */
  async getBinary(path, params = {}) {
    const { response, timer } = await this.#send("GET", path, params || {});
    try {
      if (!response.ok) {
        const payload = parseJson(await response.text());
        throw new CocomapHttpError(payload.message || `HTTP ${response.status}`, {
          error: payload.error,
          meta: payload.meta,
          statusCode: response.status,
        });
      }
      if (response.headers.get("x-cocomap-ok") !== "1") {
        throw new CocomapError("网关未标记 binary 成功（缺少 X-Cocomap-Ok）", {
          statusCode: response.status,
        });
      }
      const contentType =
        (response.headers.get("content-type") || "").split(";")[0]?.trim().toLowerCase() || "";
      if (!contentType.startsWith("image/")) {
        throw new CocomapError("binary 成功响应缺少 image/* Content-Type", {
          statusCode: response.status,
        });
      }
      const bytes = await response.arrayBuffer();
      if (!bytes.byteLength) {
        throw new CocomapError("binary 成功但无字节流", { statusCode: response.status });
      }
      return new CocomapBinaryResponse({ contentType, bytes, size: bytes.byteLength });
    } finally {
      clearTimeout(timer);
    }
  }

  async #requestJson(method, path, params, postBodyParam) {
    const { response, timer } = await this.#send(method, path, params, postBodyParam);
    try {
      const body = await response.text();
      const payload = parseJson(body);
      if (!response.ok) {
        throw new CocomapHttpError(payload.message || `HTTP ${response.status}`, {
          error: payload.error,
          meta: payload.meta,
          statusCode: response.status,
        });
      }
      if (!payload.ok) {
        throw new CocomapError(payload.message || "API 调用失败", {
          error: payload.error,
          meta: payload.meta,
          statusCode: response.status,
        });
      }
      return new CocomapResponse(payload);
    } finally {
      clearTimeout(timer);
    }
  }

  async #send(method, path, params, postBodyParam) {
    const query = { ...params };
    /** @type {string|undefined} */
    let bodyText;
    const headers = {
      Authorization: `Bearer ${this.apiKey}`,
      Accept: "application/json",
      "User-Agent": `cocomap-js/${SDK_VERSION} provider/${this.provider}`,
      [PROVIDER_HEADER]: this.provider,
    };
    if (method === "POST") {
      if (!postBodyParam) throw new Error("POST 缺 postBodyParam");
      bodyText = serializePostBody(query[postBodyParam], postBodyParam);
      delete query[postBodyParam];
      headers["Content-Type"] = "application/json;charset=UTF-8";
    }
    const url = buildUrl(this.baseUrl, path, query);
    const controller = new AbortController();
    const timer = setTimeout(() => controller.abort(), this.timeoutMs);
    try {
      const response = await this.fetchImpl(url, {
        method,
        headers,
        ...(bodyText !== undefined ? { body: bodyText } : {}),
        signal: controller.signal,
      });
      return { response, timer };
    } catch (err) {
      clearTimeout(timer);
      throw new CocomapHttpError(err instanceof Error ? err.message : String(err), {
        statusCode: null,
      });
    }
  }
}

function buildUrl(baseUrl, path, params) {
  const query = new URLSearchParams();
  for (const [key, value] of Object.entries(params)) {
    if (value !== null && value !== undefined && value !== "") {
      query.set(key, String(value));
    }
  }
  return `${baseUrl}${path}${query.size ? `?${query.toString()}` : ""}`;
}

function serializePostBody(raw, paramName) {
  if (raw == null || raw === "") throw new Error(`POST body 参数 ${paramName} 缺失`);
  if (typeof raw === "string") {
    const trimmed = raw.trim();
    JSON.parse(trimmed);
    return trimmed;
  }
  return JSON.stringify(raw);
}

function parseJson(body) {
  if (!body) throw new Error("空响应体");
  const parsed = JSON.parse(body);
  if (typeof parsed !== "object" || parsed === null || Array.isArray(parsed)) {
    throw new Error("响应必须是 JSON 对象");
  }
  return parsed;
}
