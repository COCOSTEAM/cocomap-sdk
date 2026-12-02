# cocomap Java SDK

可可地图 Open API 官方 Java 客户端 **v2**（Java 11+，无第三方运行时依赖）。厂命名空间：`getAmap()` / `getTencent()` / `getBaidu()`。

默认 API 地址：`https://map.culture09.xyz`（本地开发可改为 `http://127.0.0.1:8788`）。

## 安装

```xml
<dependency>
  <groupId>com.cocomap</groupId>
  <artifactId>cocomap</artifactId>
  <version>2.0.0</version>
</dependency>
```

本地开发：

```bash
cd sdk/java && mvn -q install
```

## 快速开始

```java
import com.cocomap.map.CocomapClient;
import com.cocomap.map.CocomapResponse;
import java.util.Map;

CocomapClient client = CocomapClient.builder()
    .apiKey("sk_coco_你的Key")
    .baseUrl("https://map.culture09.xyz")
    .build();

CocomapResponse result = client.getAmap().placeText(
    Map.of("keywords", "天河公园", "city", "广州")
);

System.out.println(result.getData());
```

## 环境变量

- `COCOMAP_API_KEY`
- `COCOMAP_BASE_URL`（默认 `https://map.culture09.xyz`）

## 测试

```bash
cd sdk/java && mvn test
```
