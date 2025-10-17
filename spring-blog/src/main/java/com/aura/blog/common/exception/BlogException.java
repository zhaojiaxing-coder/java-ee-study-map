package com.aura.blog.common.exception;

import lombok.Getter;

/**
 * 自定义博客异常类
 * 继承自 RuntimeException，用于处理博客系统中的业务异常
 */
@Getter
public class BlogException extends RuntimeException{
    /** 异常码 */
    private int code;
    
    /** 异常信息 */
    private final String message;

    /**
     * 构造函数
     * 
     * @param message 异常信息
     */
    public BlogException(String message) {
        this.message = message;
    }

    /**
     * 构造函数
     * 
     * @param code 异常码
     * @param message 异常信息
     */
    public BlogException(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
