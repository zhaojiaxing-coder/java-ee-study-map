# Java EE Study Map

<p align="center">
  <b>按主题组织的 Java 学习代码库。</b><br/>
  <sub>Java 学习地图 · 数据结构/算法 → Java 进阶/并发 → 操作系统/网络/数据库 → Servlet/Spring → 完整项目</sub>
</p>

<p align="center">
  <a href="https://github.com/zhaojiaxing-coder/java-ee-study-map"><img src="https://img.shields.io/github/stars/zhaojiaxing-coder/java-ee-study-map?style=flat-square&logo=github&label=Stars" alt="GitHub Stars"></a>
  <a href="https://github.com/zhaojiaxing-coder/java-ee-study-map"><img src="https://img.shields.io/github/forks/zhaojiaxing-coder/java-ee-study-map?style=flat-square&logo=github&label=Forks" alt="GitHub Forks"></a>
  <br/>
  <img src="https://img.shields.io/badge/Java-8%20/%2017-2F74C0?style=flat-square&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Maven-3.8+-C71A36?style=flat-square&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Spring%20Boot-2.x%20/%203.x-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring%20Boot">
  <img src="https://img.shields.io/badge/MySQL-8-4479A1?style=flat-square&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Servlet-3.1-000000?style=flat-square" alt="Servlet">
  <img src="https://img.shields.io/badge/MyBatis--1A9C83?style=flat-square" alt="MyBatis">
</p>

<p align="center">
  <sub><code>577 个 Java 文件</code> · <code>1701 个文件</code> · <code>21 个 Maven 模块</code> · <code>60 个独立练习目录</code></sub>
</p>

---

## 流程

```mermaid
flowchart LR
  A["语言与数据结构<br/>ArrayList · BinaryTree · Sort"] --> B["算法<br/>Top_200 · 滑动窗口 · 动态规划"]
  B --> C["Java 进阶<br/>Thread · IO · 网络 · 反射"]
  C --> D["计算机基础<br/>HD_OS · hd-internet · hd-database"]
  D --> E["Web 与框架<br/>Servlet → Spring MVC → Spring Boot → MyBatis"]
  E --> F["完整项目<br/>spring-blog · spring-book · Blog_System"]
```

---

## 这个仓库是什么

**Java EE Study Map 是一份按主题组织的 Java 学习代码库**：从手写数据结构与算法，到 Java 并发、IO、网络，再到操作系统/数据库课程实验，最后到 Servlet、Spring MVC、Spring Boot、MyBatis 与两个完整业务项目。每个目录是一个独立练习，不构成统一构建，按需进入即可。

这不是一个可以直接启动的单体应用，而是一个按主题沉淀的 **Java 学习代码库**。每个目录基本对应一个独立练习：有的是一道算法题，有的是一组数据结构实现，有的是课程实验，有的是一个能跑起来的 Spring Boot 小项目。

仓库里既有 `spring-blog` 这种带 JWT、MyBatis-Plus、Swagger 的完整博客系统，也有 `ArrayList`、`BinaryTree` 这种几十行的数据结构练习；既有 `HD_OS` 的银行家算法与进程调度，也有 `hd-internet` 的 Socket 与 HTTP 服务器。它们共用同一个仓库，但**彼此不构成一个统一构建**——阅读时按目录进入即可。

## 推荐阅读路线

| 阶段 | 看什么 | 目标 |
|---|---|---|
| 1. 语言与数据结构 | `ArrayList`、`LinkedList`、`Stack`、`Queue`、`BinaryTree`、`Map-Set`、`Sort` | 把集合与常见数据结构手写一遍 |
| 2. 算法 | `Top_200`、`codetop-rush`、`HD_Algorithm`、`Sliding_Window`、`OptimizationAlgorithm` | 刷题 + 经典算法模板 |
| 3. Java 进阶 | `Thread`、`Thread1`、`offer-tread`、`File_IO`、`IO_Stream`、`NetWork_Programming`、`myreflect` | 并发、IO、网络、反射 |
| 4. 计算机基础 | `HD_DS`、`HD_OS`、`hd-internet`、`hd-database` | 数据结构课程设计、OS 实验、HTTP / 数据库实现 |
| 5. Web 与框架 | `Hello_Servlet`、`MessageWall`、`SpringMVC_Demo`、`SpringBoot-Demo`、`Mybaits_Demo2`、`MybatisPlus_Demo` | Servlet → Spring MVC → Spring Boot → MyBatis |
| 6. 完整项目 | `spring-blog`、`spring-book`、`Blog_System` | 把前面学到的东西串成一个可运行系统 |

## 两个可以单独看的完整项目

### Aura 博客系统 · `spring-blog`

基于 Spring Boot 3.2 + MyBatis-Plus + JWT + SpringDoc 的博客管理平台，包含用户注册登录、博客增删改查、按作者查询、标题搜索与逻辑删除。仓库内已有独立 README：

- 目录：[`spring-blog/`](./spring-blog)
- 文档：[`spring-blog/README.md`](./spring-blog/README.md)
- 技术：Java 17 · Spring Boot 3.2 · MyBatis-Plus 3.5.5 · MySQL · JWT · Swagger

### 图书借阅系统 · `spring-book`

基于 Spring Boot + MyBatis-Plus 的图书借阅管理工程，按业务拆成图书、分类、借阅记录、用户与管理员几个控制器，带分页、Swagger、CORS、审计字段填充等基础设施。

- 目录：[`spring-book/`](./spring-book)
- 技术：Java 17 · Spring Boot · MyBatis-Plus · MySQL · Swagger
- 适合看：一个中小型业务系统怎么分层、怎么做分页与借阅记录

## 模块地图

### 数据结构与算法

| 目录 | 内容 |
|---|---|
| `ArrayList` / `LinkedList` | 顺序表与链表的增删改查、扩容、边界处理 |
| `Stack` / `Queue` / `Stack-Queue` / `PriorityQueue` | 栈、队列、优先队列的手写实现 |
| `BinaryTree` / `Tree` | 二叉树遍历、递归与迭代写法 |
| `Map-Set` | 哈希表与集合的底层练习 |
| `Sort` | 常见排序算法的实现与对比 |
| `Sliding_Window` | 滑动窗口专题 |
| `Advance_DataStructure` | 进阶数据结构练习 |
| `HD_DS` | 数据结构课程设计：单链表、双向链表、循环链表、完全二叉树等 |
| `HD_Algorithm` | 动态规划、贪心、N 皇后、最短路径、最大子数组等 |
| `OptimizationAlgorithm` | 优化算法练习 |
| `Top_200` / `codetop-rush` | 高频面试题与 CodeTop 题单，按专题 / 日期组织 |
| `code-rush` / `top200` | 题单索引与占位目录 |

### Java 基础与进阶

| 目录 | 内容 |
|---|---|
| `Enum` | 枚举类型与枚举驱动逻辑 |
| `File_IO` / `IO_Stream` | 文件读写、字节流 / 字符流、缓冲流 |
| `NetWork_Programming` | TCP / UDP Socket 编程 |
| `Thread` / `Thread1` | 线程创建、同步、锁、线程池等并发练习 |
| `offer-tread` | 并发进阶：阻塞队列、线程池、定时器、双重检查锁 |
| `myreflect` | 反射、注解与动态调用 |
| `SingleDesign` | 单例模式等设计模式练习 |
| `HD_Project` | Java 课程综合练习：继承、多态、接口、宠物商店等 |
| `untitled` / `untitled1` / `untitled2` | IDE 默认名目录：面向对象、多态、动物模拟等零散练习 |
| `J138` / `P1` / `Preactice` / `Test2` / `test` | 课程与课堂练习 |
| `EE_TestDemo` | Java EE 课程示例与课堂练习 |
| `jdbc` | JDBC 连接、增删改查与 MySQL 驱动练习 |

### 计算机基础

| 目录 | 内容 |
|---|---|
| `hd-os` | 内存管理、内存文件系统、银行家算法、进程调度、PCB |
| `hd-internet` | Socket 客户端 / 服务端、CRC 校验、HTTP 服务器、请求处理 |
| `hd-database` | 简易 DBMS：表、列、SQL 解析、DBManager |
| `HD_DS` | 数据结构课程实验（链表、树、图等） |

### Web、Servlet 与前端

| 目录 | 内容 |
|---|---|
| `Hello_Servlet` / `Hello_Servlet2` | Servlet 入门、Maven Web 工程 |
| `MessageWall` / `Message_Wall` | Servlet 留言墙：表单、会话、JDBC |
| `jq-study` | jQuery 与静态页面练习 |
| `前端代码` | HTML 页面练习（留言墙、登录页等） |
| `Blog_System` | Java SE + JDBC 的博客系统：`Blog`、`BlogDAO`、`DBUtil` |

### Spring 与持久层

| 目录 | 内容 |
|---|---|
| `Maven-Demo` | Maven 工程结构入门 |
| `SpringBoot-Demo` / `SpringBoot_Demo` | Spring Boot 启动、Controller、测试 |
| `SpringMVC_Demo` / `SpringWebMVC` | Spring MVC 请求 / 响应、JSON、Session |
| `Mybaits_Demo2` | MyBatis 注解与 XML 两种 Mapper 写法 |
| `MybatisPlus_Demo` | MyBatis-Plus 基础 CRUD |
| `TestKnei4j` | Knife4j / OpenAPI 接口文档练习 |
| `untitled1` / `demo1` / `test001` / `test5` | Spring Boot 脚手架与课堂练习 |
| `spring-blog` / `spring-book` | 完整业务项目 |

## 怎么运行

这个仓库不是统一的多模块工程，运行方式按目录区分：

**Maven / Spring Boot 模块**（含 `pom.xml` 的目录，共 21 个）：

```bash
cd spring-blog
mvn spring-boot:run
# 或
mvn clean package && java -jar target/*.jar
```

**普通 IDEA 工程**（只有 `src/`，没有 `pom.xml`）：

直接用 IntelliJ IDEA 打开对应目录，按 `src` 下的 `main` 方法运行。JDK 版本以各目录的 SDK 配置为准：部分练习是 Java 8，Spring Boot 项目是 Java 17。

**需要数据库的模块**：

`spring-blog`、`spring-book`、`Blog_System`、`hd-database` 需要 MySQL。运行前按各模块的 `application.yml` 或代码中的连接配置建库、改账号；`spring-blog` 的表结构见其独立 README。

## 仓库约定与说明

- **目录即主题**：一个目录通常是一个独立练习，不保证目录名与内容完全对应；`untitled`、`test5` 这类 IDE 默认名保留了当时的练习上下文。
- **不追求统一构建**：不同目录的 JDK、Spring Boot、Maven 版本可能不同，这是学习过程留下的真实状态，不是多模块工程。
- **部分目录是占位**：`code-rush`、`top200`、`demo2`、`Baidu` 等只有索引或配置文件，内容在其他目录或外部仓库。
- **完整项目优先看两个**：如果想看工程化写法，直接从 `spring-blog` 和 `spring-book` 开始，不必逐个翻练习目录。
- **数据库密码**：示例模块的 `application.yml` 使用 `${DB_PASSWORD:123456}`，默认值是本地开发占位，部署时请用环境变量覆盖。

## 文档

- [目录索引](docs/INDEX.md)：由 `scripts/generate_index.py` 扫描顶层目录生成
- [文档索引](docs/README.md)
- [贡献指南](CONTRIBUTING.md)
- [安全策略](SECURITY.md)
- [变更记录](CHANGELOG.md)
- [给生成式引擎的摘要](docs/llms.txt)

## 补充工具

- `Sort/src/SortBenchmark.java`：同一组随机数据对比插入、归并、快速与计数排序，直接运行 `main`。
- `scripts/generate_index.py`：新增或移动目录后重新生成 `docs/INDEX.md`。

## License

[MIT](LICENSE)

---

<p align="center">
  <sub>这份仓库记录的是学习路径，不是最终架构。按主题取用即可。</sub>
</p>
