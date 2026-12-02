/**
 * @file types.js
 * @description 响应类型与 SDK 版本常量
 */

export const DEFAULT_BASE_URL = "https://map.culture09.xyz";
export const DEFAULT_TIMEOUT_MS = 20_000;
export const SDK_VERSION = "2.0.0";

/** @param {Record<string, unknown>} payload */
export class CocomapResponse {
  constructor(payload) {
    this.ok = Boolean(payload.ok);
    this.data = payload.data;
    this.raw = payload;
  }
}

/** binary 成功响应（静态图等） */
export class CocomapBinaryResponse {
  /**
   * @param {{ contentType: string, bytes: ArrayBuffer, size: number }} opts
   */
  constructor({ contentType, bytes, size }) {
    this.ok = true;
    this.contentType = contentType;
    this.bytes = bytes;
    this.size = size;
  }
}
