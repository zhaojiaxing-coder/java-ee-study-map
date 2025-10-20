# Aura博客系统

Aura博客系统是一个基于Spring Boot开发的博客管理平台，提供用户认证、博客文章的增删改查等核心功能。

## 技术栈

- **框架**: Spring Boot 3.2.0
- **ORM**: MyBatis-Plus 3.5.5
- **安全**: JWT (jjwt 0.11.5)
- **构建工具**: Maven
- **语言**: Java 17
- **数据库**: MySQL
- **API文档**: SpringDoc OpenAPI

## 功能特性

### 用户管理
- 用户注册与登录（JWT Token认证）
- 用户信息查看与更新
- 用户删除（逻辑删除）
- 用户列表查看

### 博客管理
- 博客发布、编辑、删除（逻辑删除）
- 博客列表查看
- 博客详情查看
- 根据作者查看博客
- 博客搜索（按标题关键字）

## API接口文档

系统集成了Swagger UI，启动后可通过以下地址访问API文档：
```
http://localhost:9090/swagger-ui.html
```

## 数据库设计

### 用户表 (user_info)
| 字段名 | 类型 | 描述 |
| --- | --- | --- |
| id | int | 用户ID（主键，自增） |
| user_name | varchar | 用户名 |
| password | varchar | 密码（MD5加密存储） |
| github_url | varchar | GitHub地址 |
| delete_flag | varchar | 删除标志（0-未删除，1-已删除） |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

### 博客表 (blog_info)
| 字段名 | 类型 | 描述 |
| --- | --- | --- |
| id | int | 博客ID（主键，自增） |
| title | varchar | 博客标题 |
| content | text | 博客内容 |
| user_id | int | 用户ID（外键） |
| delete_flag | int | 删除标志（0-未删除，1-已删除） |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

## 接口列表

### 用户相关接口
- `POST /userInfo/login` - 用户登录
- `GET /userInfo/getUserInfo` - 获取用户信息
- `GET /userInfo/getAuthorInfo` - 获取博客作者信息
- `GET /userInfo/list` - 获取用户列表
- `GET /userInfo/detail` - 获取用户详情
- `POST /userInfo/create` - 创建用户
- `POST /userInfo/update` - 更新用户
- `POST /userInfo/delete` - 删除用户

### 博客相关接口
- `GET /blogInfo/getList` - 获取博客列表
- `GET /blogInfo/getBlogDetail` - 获取博客详情
- `POST /blogInfo/add` - 添加博客
- `POST /blogInfo/update` - 更新博客
- `POST /blogInfo/delete` - 删除博客
- `GET /blogInfo/getBlogsByUserId` - 根据用户ID获取博客列表
- `GET /blogInfo/search` - 搜索博客

## 项目结构

```
src/main/java/com/aura/blogInfo
├── common
│   ├── advice     → 全局异常处理和响应处理
│   ├── constant   → 系统常量
│   ├── exception  → 自定义异常
│   ├── interceptor → 登录拦截器
│   └── util       → 工具类（JWT、MD5、Bean转换）
├── config         → Web配置
├── controller     → 控制器层
├── dto            → 数据传输对象
│   ├── request    → 请求DTO
│   └── response   → 响应DTO
├── entity         → 实体类
├── enums          → 枚举类
├── mapper         → MyBatis-Plus Mapper接口
├── service        → 服务层接口及实现
│   └── impl       → 服务实现类
└── SpringBlogApplication.java → 启动类

src/main/resources
├── static         → 静态资源文件
├── application.yml → 配置文件
└── mapper         → MyBatis XML映射文件
```

## 配置说明

### 数据库配置
在 `application.yml` 中配置数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/java_blog_spring?characterEncoding=utf8&useSSL=false&allowPublicKeyRetrieval=true
    username: root
    password: 123456
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 服务端口配置
默认服务端口为9090：

```yaml
server:
  port: 9090
```

## 部署说明

1. 确保已安装Java 17和MySQL数据库
2. 创建数据库 `java_blog_spring`
3. 执行SQL脚本创建表结构
4. 修改 `application.yml` 中的数据库连接配置
5. 使用Maven构建项目：
   ```bash
   mvn clean package
   ```
6. 运行项目：
   ```bash
   java -jar target/spring-blogInfo-1.0-SNAPSHOT.jar
   ```

## 开发说明

### 添加新的API接口
1. 在对应的Controller中添加新的接口方法
2. 在Service接口中定义业务方法
3. 在Service实现类中实现业务逻辑
4. 添加相应的DTO类（如果需要）

### 添加新的实体类
1. 在entity包中创建实体类
2. 创建对应的Mapper接口
3. 在Mapper XML文件中编写SQL映射（如果需要复杂查询）
4. 创建Service接口及实现类
5. 在Controller中添加对应的接口方法

## 贡献者

Aura博客系统由Aura开发团队维护。

## 许可证

本项目采用Apache 2.0许可证。