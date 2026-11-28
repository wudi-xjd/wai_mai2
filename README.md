# wai_mai2 · 订单分页查询

Spring Boot 4 + MyBatis + PageHelper 的分页查询最小示例。

## 接口

GET /orders?page=1&size=10

返回：{"code":1,"data":{"total":10,"records":[...]},"msg":null}

## 怎么跑

1. MySQL 建库 `demooo`，建 `orders` 表
2. 改 `application.yml` 里的账号密码
3. `mvnw spring-boot:run`

## 结构

controller / service / mapper / entity / dto / result

## 已知问题

- 账号密码写死在 yml 里
- 没做 size 上限校验（能传 10000）