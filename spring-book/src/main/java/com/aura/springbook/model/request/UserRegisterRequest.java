package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户注册请求类
 */
@Data
public class UserRegisterRequest {
    /**
     * 用户注册时使用的用户名，需唯一
     */
    private String username;
    
    /**
     * 用户注册时设置的密码
     */
    private String password;
    
    /**
     * 用户的真实姓名
     */
    private String realName;
    
    /**
     * 用户的联系电话
     */
    private String phone;
}