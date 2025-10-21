package com.aura.springbook;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.aura.springbook.mapper")
@OpenAPIDefinition(info = @Info(title = "图书管理系统API", version = "1.0", description = "图书管理系统API文档"))
public class SpringBookApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBookApplication.class, args);
    }

}