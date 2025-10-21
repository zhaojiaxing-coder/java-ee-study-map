package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 修改密码请求类
 * 
 * 用于接收用户修改密码的请求参数
 * 
 * 字段说明：
 * - newPassword: 新密码
 */
@Data
public class ChangePasswordRequest {
    /**
     * 新密码
     * 
     * 用户要设置的新密码
     */
    private String newPassword;
}