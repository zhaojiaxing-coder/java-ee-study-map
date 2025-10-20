package com.aura.springbook.model.request;

import lombok.Data;

@Data
public class UserLoginRequest {
    /**
     * 用户名（登录名）
     */
    private String username;
    
    /**
     * 密码
     */
    private String password;
}