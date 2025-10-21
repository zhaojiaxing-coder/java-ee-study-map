package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户注册请求类
 * 
 * 用于接收用户注册的请求参数
 * 
 * 字段说明：
 * - username: 用户名（登录名）
 * - password: 密码
 * - realName: 真实姓名
 * - phone: 联系电话
 */
@Data
public class UserRegisterRequest {
    /**
     * 用户名（登录名）
     * 
     * 用户注册时使用的用户名，需唯一
     */
    private String username;
    
    /**
     * 密码
     * 
     * 用户注册时设置的密码
     */
    private String password;
    
    /**
     * 真实姓名
     * 
     * 用户的真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     * 
     * 用户的联系电话
     */
    private String phone;
}