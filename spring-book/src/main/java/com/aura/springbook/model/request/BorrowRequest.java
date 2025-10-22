package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 借阅请求类
 */
@Data
public class BorrowRequest {
    /**
     * 发起借阅请求的用户ID
     */
    private Long userId;

    /**
     * 要借阅的图书ID
     */
    private Long bookId;
}