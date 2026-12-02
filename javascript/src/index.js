/**
 * @file index.js
 * @description @cocomap/map 入口（SDK v2：厂命名空间）
 */

export {
  CocomapClient,
  CocomapResponse,
  CocomapBinaryResponse,
  DEFAULT_BASE_URL,
  DEFAULT_TIMEOUT_MS,
  SDK_VERSION,
} from "./client.js";
export { CocomapError, CocomapHttpError } from "./errors.js";
export { PROVIDER_HEADER, ProviderClient } from "./provider-client.js";
