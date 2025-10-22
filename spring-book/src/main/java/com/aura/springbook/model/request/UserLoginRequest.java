package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户登录请求类
 */
@Data
public class UserLoginRequest {
    /**
     * 用户登录时使用的用户名
     */
    private String username;
    
    /**
     * 用户登录时使用的密码
     */
    private String password;
}