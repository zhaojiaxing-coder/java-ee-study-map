package com.aura.springbook.model.request;

import lombok.Data;

@Data
public class BorrowRequest {
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 图书ID
     */
    private Long bookId;
}