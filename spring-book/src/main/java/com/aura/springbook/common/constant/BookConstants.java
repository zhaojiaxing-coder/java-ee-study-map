package com.aura.springbook.common.constant;

/**
 * 图书相关常量
 * <p>
 * 集中管理项目中的常量定义，提高可维护性
 * <p>
 * 包含以下常量分类：
 * 1. 分页参数：默认页码、页面大小、最大页面大小
 * 2. 图书状态：可用、已借阅
 * 3. 响应消息：成功/失败消息
 * 4. 错误消息：各种错误情况的提示信息
 * 5. HTTP状态码：常用的HTTP状态码
 * 6. 用户角色：用户角色常量
 * 7. 正则表达式：常用的正则表达式模式
 */
public class BookConstants {

    /**
     * 默认分页参数
     * <p>
     * 用于分页查询时的默认值设置
     */
    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * 图书状态
     * <p>
     * 表示图书的当前状态
     */
    public static final String BOOK_STATUS_AVAILABLE = "available";
    public static final String BOOK_STATUS_BORROWED = "borrowed";

    /**
     * 响应消息
     * <p>
     * 操作成功时返回的标准消息
     */
    public static final String MSG_BOOK_BORROW_SUCCESS = "借阅成功";
    public static final String MSG_BOOK_RETURN_SUCCESS = "归还成功";
    public static final String MSG_BOOK_BORROW_FAIL = "借阅失败";
    public static final String MSG_BOOK_RETURN_FAIL = "归还失败";

    /**
     * 错误消息
     * <p>
     * 各种错误情况的标准提示信息
     */
    public static final String ERROR_BOOK_NOT_FOUND = "图书不存在";
    public static final String ERROR_BOOK_STOCK_EMPTY = "图书库存不足";
    public static final String ERROR_USER_NOT_FOUND = "用户不存在";
    public static final String ERROR_BORROW_RECORD_NOT_FOUND = "借阅记录不存在";

    /**
     * HTTP状态码
     * <p>
     * 常用的HTTP状态码常量
     */
    public static final int HTTP_STATUS_OK = 200;
    public static final int HTTP_STATUS_UNAUTHORIZED = 401;
    public static final int HTTP_STATUS_FORBIDDEN = 403;
    public static final int HTTP_STATUS_NOT_FOUND = 404;

    /**
     * 用户角色
     * <p>
     * 用户角色字符串常量，与UserRoleEnum对应
     */
    public static final String ROLE_USER = "USER";
    public static final String ROLE_ADMIN = "ADMIN";

}