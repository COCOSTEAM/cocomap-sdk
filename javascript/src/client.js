/**
 * @file client.js
 * @description @cocomap/map 根客户端：组装 amap / tencent / baidu（SDK v2）
 */
import { ProviderClient } from "./provider-client.js";
import {
  CocomapBinaryResponse,
  CocomapResponse,
  DEFAULT_BASE_URL,
  DEFAULT_TIMEOUT_MS,
  SDK_VERSION,
} from "./types.js";
import { attachAmapMethods } from "./generated/amap.services.js";
import { attachTencentMethods } from "./generated/tencent.services.js";
import { attachBaiduMethods } from "./generated/baidu.services.js";

export {
  CocomapBinaryResponse,
  CocomapResponse,
  DEFAULT_BASE_URL,
  DEFAULT_TIMEOUT_MS,
  SDK_VERSION,
};

class AmapClient extends ProviderClient {}
class TencentClient extends ProviderClient {}
class BaiduClient extends ProviderClient {}

attachAmapMethods(AmapClient);
attachTencentMethods(TencentClient);
attachBaiduMethods(BaiduClient);

export class CocomapClient {
  /**
   * @param {{ apiKey?: string, baseUrl?: string, timeoutMs?: number, fetchImpl?: typeof fetch }} [options]
   */
  constructor(options = {}) {
    const apiKey = options.apiKey || process.env.COCOMAP_API_KEY || "";
    const baseUrl = (options.baseUrl || process.env.COCOMAP_BASE_URL || DEFAULT_BASE_URL).replace(
      /\/$/,
      "",
    );
    const timeoutMs = options.timeoutMs ?? DEFAULT_TIMEOUT_MS;
    const fetchImpl = options.fetchImpl ?? globalThis.fetch;

    if (!apiKey) {
      throw new Error("请提供 apiKey 或设置环境变量 COCOMAP_API_KEY");
    }
    if (!fetchImpl) {
      throw new Error("当前环境无 fetch，请传入 fetchImpl（Node 18+ 或浏览器）");
    }

    const shared = { apiKey, baseUrl, timeoutMs, fetchImpl };
    this.amap = new AmapClient({ ...shared, provider: "amap" });
    this.tencent = new TencentClient({ ...shared, provider: "tencent" });
    this.baidu = new BaiduClient({ ...shared, provider: "baidu" });
  }
}
