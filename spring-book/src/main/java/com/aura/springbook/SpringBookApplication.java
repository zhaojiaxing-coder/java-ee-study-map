package com.aura.springbook;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 图书管理系统主应用启动类
 * <p>
 * 系统功能概述：
 * 1. 用户管理：注册、登录、个人信息管理、密码修改
 * 2. 图书管理：图书分类管理、图书信息管理（增删改查）
 * 3. 借阅管理：图书借阅、归还、借阅记录查询
 * 4. 权限控制：普通用户和管理员角色区分，管理员具有特殊权限
 * <p>
 * 技术栈：
 * - Spring Boot 3.x
 * - MyBatis-Plus
 * - MySQL
 * - Knife4j (Swagger API文档)
 * <p>
 * 启动后访问：
 * - API文档：http://localhost:9090/doc.html
 * - 健康检查：http://localhost:9090/actuator/health
 * -  前端  : http://127.0.0.1:9090/frontend/index.html
 */
@SpringBootApplication
@MapperScan("com.aura.springbook.mapper")
@OpenAPIDefinition(info = @Info(title = "图书管理系统API", version = "1.0", description = "图书管理系统API文档"))
public class SpringBookApplication {

    /**
     * 应用程序入口点
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringBookApplication.class, args);
    }

}