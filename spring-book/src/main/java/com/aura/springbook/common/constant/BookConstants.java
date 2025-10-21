package com.aura.springbook.common.constant;

/**
 * 图书相关常量
 * 集中管理项目中的常量定义，提高可维护性
 */
public class BookConstants {
    
    /**
     * 默认分页参数
     */
    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;
    
    /**
     * 图书状态
     */
    public static final String BOOK_STATUS_AVAILABLE = "available";
    public static final String BOOK_STATUS_BORROWED = "borrowed";
    
    /**
     * 响应消息
     */
    public static final String MSG_BOOK_BORROW_SUCCESS = "借阅成功";
    public static final String MSG_BOOK_RETURN_SUCCESS = "归还成功";
    public static final String MSG_BOOK_BORROW_FAIL = "借阅失败";
    public static final String MSG_BOOK_RETURN_FAIL = "归还失败";
    
    /**
     * 错误消息
     */
    public static final String ERROR_BOOK_NOT_FOUND = "图书不存在";
    public static final String ERROR_BOOK_STOCK_EMPTY = "图书库存不足";
    public static final String ERROR_USER_NOT_FOUND = "用户不存在";
    public static final String ERROR_BORROW_RECORD_NOT_FOUND = "借阅记录不存在";
    
    /**
     * HTTP状态码
     */
    public static final int HTTP_STATUS_OK = 200;
    public static final int HTTP_STATUS_UNAUTHORIZED = 401;
    public static final int HTTP_STATUS_FORBIDDEN = 403;
    public static final int HTTP_STATUS_NOT_FOUND = 404;
    
    /**
     * 用户角色
     */
    public static final String ROLE_USER = "USER";
    public static final String ROLE_ADMIN = "ADMIN";
    
    /**
     * 正则表达式
     */
    public static final String REGEX_PHONE = "^1[3-9]\\d{9}$";
}