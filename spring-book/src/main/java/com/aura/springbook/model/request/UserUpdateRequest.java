package com.aura.springbook.model.request;

import lombok.Data;

@Data
public class UserUpdateRequest {
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     */
    private String phone;
}