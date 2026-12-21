# com.klook.travel · 旅游产品预订 Java SDK

面向渠道合作方的旅游产品预订 SDK，封装产品查询、库存锁定、下单与取消四类接口。
Maven 坐标 `com.klook.travel:klook-booking-sdk`，包名 `com.klook.travel`。

## 目录

```
pom.xml   Maven 构建描述
src/      Java 源码
```

## 服务标识

- 包名与坐标：`com.klook.travel`
- artifactId：`klook-booking-sdk`
- 区域网关：`https://booking-gw.klook-inner.corp/v3`
- 标识出现在：`README.md`、`pom.xml` 的 `groupId`、`src/main/java/com/klook/travel/BookingClient.java` 的包声明与 `NAMESPACE`

## 使用

```java
BookingClient client = new BookingClient("SG", "KL-APP-3C81");
String url = client.availabilityEndpoint("TYO-1024", "2027-01-12");
```

`region` 为站点区域码（SG/HK/JP/KR），`apiKey` 由渠道管理后台分配。

## 字段说明

| 字段 | 说明 |
|---|---|
| `NAMESPACE` | Java 命名空间 |
| `API_BASE` | 区域网关基地址 |
| `CONNECT_TIMEOUT_MS` | 连接超时（毫秒） |
| `region` | 站点区域码 |
| `productCode` | 产品编码 |
| `travelDate` | 出行日期 `yyyy-MM-dd` |

## 已知问题

- 库存锁定默认 15 分钟自动释放，超时需重新锁定。
- 跨境产品退改规则差异较大，取消前需先调用规则查询接口。
- 区域网关返回 429 时客户端按 1s 退避重试，最多 2 次。

## 维护

渠道开放平台组。
