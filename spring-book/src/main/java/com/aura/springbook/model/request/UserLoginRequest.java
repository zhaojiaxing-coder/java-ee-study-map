package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户登录请求类
 * 
 * 用于接收用户登录的请求参数
 * 
 * 字段说明：
 * - username: 用户名（登录名）
 * - password: 密码
 */
@Data
public class UserLoginRequest {
    /**
     * 用户名（登录名）
     * 
     * 用户登录时使用的用户名
     */
    private String username;
    
    /**
     * 密码
     * 
     * 用户登录时使用的密码
     */
    private String password;
}