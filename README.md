# mall4cloud-common-api

- **所属系统**：mall4cloud 微服务商城（开源版）
- **仓库角色**：LIBRARY

## 仓库内容

公共基础库与服务间契约（16 个子模块）：mall4cloud-common 下 common-core 统一响应/异常/分页/工具、common-database 数据源与 MyBatis、common-cache Redis 缓存、common-security 认证鉴权、common-order 订单通用、common-rocketmq 消息封装；mall4cloud-api 下 10 个 api-* 模块定义服务间 OpenFeign 接口与 DTO（api-auth / api-biz / api-rbac / api-leaf / api-product / api-multishop / api-user / api-order / api-search / api-platform）。common-security 与 common-database 反向依赖部分 api-* 模块，两者须同仓构建，故合并为一个基础仓库。

Maven 模块：

- `mall4cloud-common`
- `mall4cloud-api`

## 技术栈

Java 17 / Spring Boot 4.0.3 / OpenFeign / Maven

## 构建与测试

- 构建命令：`mvn -q -DskipTests install`
- 测试命令：`mvn -q test`

## 仓库依赖关系

- 依赖上游（提供方）：无
- 被以下仓库依赖（调用方）：`mall4cloud-auth`、`mall4cloud-rbac`、`mall4cloud-leaf`、`mall4cloud-platform`、`mall4cloud-multishop`、`mall4cloud-product`、`mall4cloud-user`、`mall4cloud-order`、`mall4cloud-search`、`mall4cloud-payment`、`mall4cloud-biz`

## 同系统仓库

- [mall4cloud-gateway](https://github.com/shenpe/mall4cloud-gateway) — ENTRY
- [mall4cloud-auth](https://github.com/shenpe/mall4cloud-auth) — SERVICE
- [mall4cloud-rbac](https://github.com/shenpe/mall4cloud-rbac) — SERVICE
- [mall4cloud-leaf](https://github.com/shenpe/mall4cloud-leaf) — SERVICE
- [mall4cloud-platform](https://github.com/shenpe/mall4cloud-platform) — SERVICE
- [mall4cloud-multishop](https://github.com/shenpe/mall4cloud-multishop) — SERVICE
- [mall4cloud-product](https://github.com/shenpe/mall4cloud-product) — SERVICE
- [mall4cloud-user](https://github.com/shenpe/mall4cloud-user) — SERVICE
- [mall4cloud-order](https://github.com/shenpe/mall4cloud-order) — SERVICE
- [mall4cloud-search](https://github.com/shenpe/mall4cloud-search) — SERVICE
- [mall4cloud-payment](https://github.com/shenpe/mall4cloud-payment) — SERVICE
- [mall4cloud-biz](https://github.com/shenpe/mall4cloud-biz) — SERVICE
- [mall4cloud-frontend-platform](https://github.com/shenpe/mall4cloud-frontend-platform) — FRONTEND
- [mall4cloud-frontend-multishop](https://github.com/shenpe/mall4cloud-frontend-multishop) — FRONTEND
- [mall4cloud-frontend-uniapp](https://github.com/shenpe/mall4cloud-frontend-uniapp) — FRONTEND
- [mall4cloud-doc](https://github.com/shenpe/mall4cloud-doc) — DOC

## 来源

本仓库由单仓 [https://github.com/shenpe/mall4cloud](https://github.com/shenpe/mall4cloud)（commit `2328bbf8284ec6f5b76ee4e4bf78e8b0a63b20d4`）拆分而来，仅保留本仓库职责范围内的模块/目录；原始项目 README 见 [README.original.md](README.original.md)。
