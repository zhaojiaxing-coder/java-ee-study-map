package com.aura.springbook.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 借阅状态枚举
 */
@AllArgsConstructor
@Getter
public enum BorrowStatusEnum {
    /**
     * 未归还
     */
    NOT_RETURNED(0, "未归还"),
    
    /**
     * 已归还
     */
    RETURNED(1, "已归还");
    
    private final int code;
    private final String description;
    
    /**
     * 根据code获取枚举
     * @param code 状态码
     * @return 对应的枚举值
     */
    public static BorrowStatusEnum fromCode(int code) {
        for (BorrowStatusEnum status : BorrowStatusEnum.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid borrow status code: " + code);
    }
}