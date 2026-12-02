/**
 * @file client.test.js
 */
import test from "node:test";
import assert from "node:assert/strict";
import { CocomapClient, CocomapError, CocomapBinaryResponse, PROVIDER_HEADER } from "../src/index.js";

function mockFetch(payload, { status = 200, headers = {} } = {}) {
  return async () =>
    new Response(typeof payload === "string" || payload instanceof ArrayBuffer ? payload : JSON.stringify(payload), {
      status,
      headers: { "Content-Type": "application/json", ...headers },
    });
}

test("amap.get 成功并带 Provider 头", async () => {
  let seenHeaders;
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: async (_url, init) => {
      seenHeaders = init.headers;
      return new Response(JSON.stringify({ ok: true, data: { status: "1" } }), {
        status: 200,
        headers: { "Content-Type": "application/json" },
      });
    },
  });
  const result = await client.amap.get("/v3/place/text", { keywords: "公园" });
  assert.equal(result.ok, true);
  assert.equal(result.data.status, "1");
  assert.equal(seenHeaders[PROVIDER_HEADER], "amap");
});

test("amap.post 成功", async () => {
  let seen;
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: async (url, init) => {
      seen = { url: String(url), method: init.method, body: init.body, provider: init.headers[PROVIDER_HEADER] };
      return new Response(JSON.stringify({ ok: true, data: { errcode: 0 } }), {
        status: 200,
        headers: { "Content-Type": "application/json" },
      });
    },
  });
  const result = await client.amap.post(
    "/v4/grasproad/driving",
    { points: '[{"x":1,"y":2}]' },
    "points",
  );
  assert.equal(result.ok, true);
  assert.equal(seen.method, "POST");
  assert.equal(seen.body, '[{"x":1,"y":2}]');
  assert.equal(seen.provider, "amap");
  assert.match(seen.url, /\/v4\/grasproad\/driving$/);
});

test("amap.getBinary 成功", async () => {
  const bytes = new Uint8Array([0x89, 0x50, 0x4e, 0x47]).buffer;
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: async () =>
      new Response(bytes, {
        status: 200,
        headers: { "Content-Type": "image/png", "X-Cocomap-Ok": "1" },
      }),
  });
  const result = await client.amap.getBinary("/v3/staticmap", { location: "1,2" });
  assert.ok(result instanceof CocomapBinaryResponse);
  assert.equal(result.contentType, "image/png");
  assert.equal(result.size, 4);
});

test("CocomapClient 缺少 apiKey", () => {
  assert.throws(() => new CocomapClient({ apiKey: "" }), /COCOMAP_API_KEY/);
});

test("amap 业务错误", async () => {
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: mockFetch({ ok: false, error: "QUOTA_EXHAUSTED", message: "额度不足" }),
  });
  await assert.rejects(() => client.amap.get("/v3/place/text"), CocomapError);
});

test("typed amap.placeText / graspDriving / staticmap", async () => {
  let lastMethod = "GET";
  let lastProvider;
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: async (_url, init) => {
      lastMethod = init.method;
      lastProvider = init.headers[PROVIDER_HEADER];
      if (init.method === "GET" && String(_url).includes("staticmap")) {
        return new Response(new Uint8Array([1, 2, 3]).buffer, {
          status: 200,
          headers: { "Content-Type": "image/png", "X-Cocomap-Ok": "1" },
        });
      }
      return new Response(JSON.stringify({ ok: true, data: {} }), {
        status: 200,
        headers: { "Content-Type": "application/json" },
      });
    },
  });
  assert.equal(typeof client.amap.placeText, "function");
  assert.equal(typeof client.tencent.get, "function");
  assert.equal(typeof client.baidu.get, "function");
  await client.amap.placeText({ keywords: "test" });
  assert.equal(lastMethod, "GET");
  assert.equal(lastProvider, "amap");
  await client.amap.graspDriving({ points: "[]" });
  assert.equal(lastMethod, "POST");
  const bin = await client.amap.staticmap({ location: "1,2" });
  assert.ok(bin instanceof CocomapBinaryResponse);
});

test("tencent / baidu 命名空间带各自 Provider 头", async () => {
  const seen = [];
  const client = new CocomapClient({
    apiKey: "sk_coco_test",
    baseUrl: "https://example.test",
    fetchImpl: async (_url, init) => {
      seen.push(init.headers[PROVIDER_HEADER]);
      return new Response(JSON.stringify({ ok: true, data: {} }), {
        status: 200,
        headers: { "Content-Type": "application/json" },
      });
    },
  });
  await client.tencent.get("/ws/geocoder/v1/", { address: "广州" });
  await client.baidu.get("/place/v2/search", { query: "公园" });
  assert.deepEqual(seen, ["tencent", "baidu"]);
});
