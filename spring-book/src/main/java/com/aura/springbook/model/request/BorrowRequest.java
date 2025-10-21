package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 借阅请求类
 * 
 * 用于接收借阅图书的请求参数
 * 
 * 字段说明：
 * - userId: 借阅用户ID
 * - bookId: 要借阅的图书ID
 */
@Data
public class BorrowRequest {
    /**
     * 用户ID
     * 
     * 发起借阅请求的用户ID
     */
    private Long userId;
    
    /**
     * 图书ID
     * 
     * 要借阅的图书ID
     */
    private Long bookId;
}