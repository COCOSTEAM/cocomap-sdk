/**
 * @file errors.js
 * @description SDK 错误类型
 */

export class CocomapError extends Error {
  /** @param {string} message @param {{ error?: string, meta?: object, statusCode?: number }} [options] */
  constructor(message, { error, meta, statusCode } = {}) {
    super(message);
    this.name = "CocomapError";
    this.error = error;
    this.meta = meta;
    this.statusCode = statusCode;
  }
}

export class CocomapHttpError extends CocomapError {
  constructor(message, options) {
    super(message, options);
    this.name = "CocomapHttpError";
  }
}
