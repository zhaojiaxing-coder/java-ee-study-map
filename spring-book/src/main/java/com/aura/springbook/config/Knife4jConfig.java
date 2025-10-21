package com.aura.springbook.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!prod") // 只在非生产环境启用
public class Knife4jConfig {

    // Knife4j configuration for Spring Boot 3.x is handled via properties
    // The required dependencies are already in pom.xml
    // No additional Java configuration needed
    
}