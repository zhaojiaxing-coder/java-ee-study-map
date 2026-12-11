# Spring Book · 图书借阅系统

基于 Spring Boot 3.4 + MyBatis-Plus 的图书借阅管理工程：图书、分类、借阅记录、用户与管理员几条业务线齐全，带分页、Knife4j 文档、CORS、审计字段自动填充。

- 技术：Java 17 · Spring Boot 3.4.5 · MyBatis-Plus 3.5.7 · MySQL 8 · Knife4j 4.4 · Hutool
- 端口：`9090`
- 数据库：`book_borrow_system`

## 分层

```text
controller/   书籍、分类、借阅、用户、管理端接口
service/      业务逻辑（接口 + impl）
mapper/       MyBatis-Plus Mapper
model/        实体、VO、请求对象
config/       MyBatis-Plus、CORS、Swagger/Knife4j、审计字段填充
common/      统一响应 R
```

## 主要接口

| 前缀 | 说明 |
|---|---|
| `/api/books` | 图书列表、分类筛选、搜索、详情 |
| `/api/categories` | 图书分类 |
| `/api/borrows` | 借阅申请、归还、按用户查询 |
| `/api/users` | 用户注册、登录、资料 |
| `/api/admin` | 管理端：分类与图书维护、用户列表 |

接口文档：启动后访问 `http://localhost:9090/doc.html`。

## 运行

1. 建库并导入表结构：`mysql -u root -p book_borrow_system < data/init.sql`
2. 配置数据库连接（`src/main/resources/application.yml`），密码可用 `DB_PASSWORD` 覆盖；
3. 启动：

```bash
mvn spring-boot:run
```

## 适合阅读的部分

- 订单/借阅状态怎么在 Service 层收口；
- MyBatis-Plus 的分页、逻辑删除与自动填充；
- 管理端与用户端接口如何共用实体、返回不同的 VO。
