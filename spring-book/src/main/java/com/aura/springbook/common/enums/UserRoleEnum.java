package com.aura.springbook.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户角色枚举
 */
@AllArgsConstructor
@Getter
public enum UserRoleEnum {
    /**
     * 普通用户
     */
    USER("USER", "普通用户"),
    
    /**
     * 管理员
     */
    ADMIN("ADMIN", "管理员");
    
    private final String code;
    private final String description;
    
    /**
     * 根据code获取枚举
     * @param code 角色码
     * @return 对应的枚举值
     */
    public static UserRoleEnum fromCode(String code) {
        for (UserRoleEnum role : UserRoleEnum.values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Invalid user role code: " + code);
    }
}