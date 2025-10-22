package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户信息更新请求类
 */
@Data
public class UserUpdateRequest {
    /**
     * 用户要更新的真实姓名
     */
    private String realName;
    
    /**
     * 用户要更新的联系电话
     */
    private String phone;
}