-- 建库
create database if not exists java_blog_spring charset utf8mb4;
use java_blog_spring;

-- 用户表（保持原有，唯一索引合理）
DROP TABLE IF EXISTS user_info;
CREATE TABLE user_info(
                          `id` INT NOT NULL AUTO_INCREMENT,
                          `user_name` VARCHAR ( 128 ) NOT NULL,
                          `password` VARCHAR ( 128 ) NOT NULL,
                          `github_url` VARCHAR ( 128 ) NULL,
                          `delete_flag` TINYINT ( 4 ) NULL DEFAULT 0,
                          `create_time` DATETIME DEFAULT now(),
                          `update_time` DATETIME DEFAULT now() ON UPDATE now(),
                          PRIMARY KEY ( id ),
                          UNIQUE INDEX idx_user_name ( user_name )  -- 唯一索引，重命名更规范
) ENGINE = INNODB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

-- 博客表（新增索引 + 外键）
drop table if exists blog_info;
CREATE TABLE blog_info (
                           `id` INT NOT NULL AUTO_INCREMENT,
                           `title` VARCHAR(200) NOT NULL,  -- 标题非空（博客必须有标题）
                           `content` TEXT NOT NULL,        -- 内容非空（博客必须有内容）
                           `user_id` INT(11) NOT NULL,     -- 关联用户非空
                           `delete_flag` TINYINT(4) NULL DEFAULT 0,
                           `create_time` DATETIME DEFAULT now(),
                           `update_time` DATETIME DEFAULT now() ON UPDATE now(),
                           PRIMARY KEY (id),
    -- 索引：按用户查询、按标题搜索、按时间排序
                           INDEX idx_user_id (user_id),
                           INDEX idx_title (title),
                           INDEX idx_create_time (create_time)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '博客表';


-- 新增用户信息
insert into user_info (user_name, password, github_url) values
                                                            ("java_coder", "123456", "https://gitee.com/have-a-cup-of-java11"),  -- Java开发者（id=1）
                                                            ("python_dev", "123456", "https://gitee.com/have-a-cup-of-java11");        -- Python开发者（id=2）

insert into blog_info (title, content, user_id) values
                                                    (
                                                        "Java 17 密封类（Sealed Classes）实战指南",
                                                        "密封类是Java 17引入的重要特性，用于限制类的继承范围。本文通过3个场景讲解其用法：\n1. 定义有限的子类集合（如enum的扩展）；\n2. 配合record实现不可变数据模型；\n3. 在DDD中封装领域对象。\n示例代码：\npublic sealed class Shape permits Circle, Rectangle { ... }\n实测密封类可减少50%的类型检查代码，推荐在框架设计中使用。",
                                                        1
                                                    ),
                                                    (
                                                        "Spring Boot 3.x 集成 Redis 最佳实践",
                                                        "Spring Boot 3.x 对Redis的支持有较大升级，本文分享生产级配置：\n1. 连接池配置（lettuce vs jedis，推荐lettuce异步模式）；\n2. 序列化方案（GenericJackson2JsonRedisSerializer 避免类型丢失）；\n3. 缓存注解@Cacheable的坑点（如key生成策略、过期时间动态设置）。\n附完整配置类和压测数据：单节点Redis支持10万QPS无压力。",
                                                        1
                                                    ),
                                                    (
                                                        "JVM 调优实战：从GC频繁到稳定运行的3个关键步骤",
                                                        "线上服务频繁Full GC？分享实战调优过程：\n1. 用JDK自带工具（jstat、jmap）定位问题（老年代占比90%+，发现大对象未释放）；\n2. 调整JVM参数（-Xms/-Xmx设为物理内存1/2，-XX:NewRatio=2，-XX:SurvivorRatio=8）；\n3. 代码层面优化（线程池复用、大集合分批处理）。\n优化后：GC耗时从300ms降至20ms，服务可用性99.99%。",
                                                        1
                                                    ),
                                                    (
                                                        "Java并发编程：CompletableFuture异步编排最佳实践",
                                                        "CompletableFuture比Thread、Future更灵活，本文总结4种核心用法：\n1. 串行执行（thenApply/thenAccept）：先查DB再调用RPC；\n2. 并行执行（allOf）：多接口同时调用并汇总结果；\n3. 异常处理（exceptionally/whenComplete）：统一捕获异步任务异常；\n4. 超时控制（orTimeout）：避免任务无限阻塞。\n附电商下单场景的异步流程示例代码。",
                                                        1
                                                    );

insert into blog_info (title, content, user_id) values
                                                    (
                                                        "Python 3.11 模式匹配（Pattern Matching）进阶",
                                                        "Python 3.10引入match-case后，3.11进一步优化了性能。本文总结3个实用技巧：\n1. 嵌套模式匹配JSON数据（替代复杂的if-elif）；\n2. 结合TypeGuard实现类型推断；\n3. 在Pydantic模型校验中的应用。\n对比测试：处理10万条JSON数据时，match-case比传统方法快30%。",
                                                        2
                                                    ),
                                                    (
                                                        "用Pandas处理亿级数据的内存优化技巧",
                                                        "Pandas处理大文件时经常内存溢出？分享4个实战技巧：\n1. 指定dtype减少内存（如int64→int32，object→category）；\n2. 分块读取（chunksize）+ 逐块处理；\n3. 用PyArrow替代默认引擎（内存占用降60%）；\n4. 临时存储到Parquet格式（比CSV省80%空间）。\n附代码示例和内存监控截图。",
                                                        2
                                                    ),
                                                    (
                                                        "Django 4.x 性能优化：从100 QPS到1000 QPS的优化之路",
                                                        "Django项目流量增长后如何扛住压力？分享5个优化点：\n1. 数据库层面：添加索引、使用select_related/prefetch_related减少查询；\n2. 缓存层面：集成Redis缓存模板和视图（cache_page装饰器）；\n3. 静态资源：用whitenoise+CDN加速静态文件；\n4. 异步任务：用Celery处理邮件发送、数据导出等耗时操作；\n5. 代码层面：避免在循环中查库，用bulk_create批量插入。\n优化前后压测数据对比及配置示例。",
                                                        2
                                                    ),
                                                    (
                                                        "Python异步编程：从asyncio到Trio的实战对比",
                                                        "异步编程是高并发场景的利器，本文对比两大框架：\n1. asyncio（Python标准库）：生态完善，但回调嵌套较繁琐，需注意事件循环线程安全；\n2. Trio（第三方库）：设计更简洁，原生支持取消和超时，避免asyncio的陷阱（如Future对象管理）。\n以爬虫场景为例：爬取1000个网页，Trio比asyncio少30%代码，且异常处理更清晰。附完整爬取代码。",
                                                        2
                                                    );