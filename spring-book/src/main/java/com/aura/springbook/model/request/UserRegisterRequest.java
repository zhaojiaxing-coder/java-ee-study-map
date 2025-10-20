package com.aura.springbook.model.request;

import lombok.Data;

@Data
public class UserRegisterRequest {
    /**
     * 用户名（登录名）
     */
    private String username;
    
    /**
     * 密码
     */
    private String password;
    
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     */
    private String phone;
}