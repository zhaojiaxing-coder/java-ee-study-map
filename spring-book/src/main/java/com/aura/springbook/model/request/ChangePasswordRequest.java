package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 修改密码请求类
 */
@Data
public class ChangePasswordRequest {
    /**
     * 新密码
     */
    private String newPassword;
}