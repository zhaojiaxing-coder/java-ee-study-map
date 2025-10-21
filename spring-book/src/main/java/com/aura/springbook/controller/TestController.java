package com.aura.springbook.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")  // Changed from "/" to "/api" to avoid conflicting with static resources
public class TestController {

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public String health() {
        return "ok";
    }
}