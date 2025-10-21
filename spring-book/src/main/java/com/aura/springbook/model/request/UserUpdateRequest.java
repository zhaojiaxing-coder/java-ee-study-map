package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 用户信息更新请求类
 * 
 * 用于接收用户更新个人信息的请求参数
 * 
 * 字段说明：
 * - realName: 真实姓名
 * - phone: 联系电话
 */
@Data
public class UserUpdateRequest {
    /**
     * 真实姓名
     * 
     * 用户要更新的真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     * 
     * 用户要更新的联系电话
     */
    private String phone;
}