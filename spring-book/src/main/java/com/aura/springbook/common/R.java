package com.aura.springbook.common;

import com.aura.springbook.exception.ResultCode;
import lombok.Data;

import java.io.Serializable;

/**
 * 通用响应结果封装类
 *
 * @param <T> 响应数据类型
 */
@Data
public class R<T> implements Serializable {

    /**
     * 状态码（参考ResultCode）
     */
    private int code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 响应数据（成功时返回，失败时可为null）
     */
    private T data;

    // 私有构造，避免直接实例化，通过静态方法创建
    private R() {
    }

    /**
     * 成功响应（无数据）
     */
    public static <T> R<T> ok() {
        return result(ResultCode.SUCCESS, null);
    }

    /**
     * 成功响应（带数据）
     */
    public static <T> R<T> ok(T data) {
        return result(ResultCode.SUCCESS, data);
    }

    /**
     * 失败响应（使用预定义的错误码）
     */
    public static <T> R<T> fail(ResultCode code) {
        return result(code, null);
    }

    /**
     * 失败响应（自定义消息，基于预定义错误码）
     */
    public static <T> R<T> fail(ResultCode code, String msg) {
        R<T> r = new R<>();
        r.code = code.getCode();
        r.message = msg;
        r.data = null;
        return r;
    }

    // 内部工具方法：组装响应
    private static <T> R<T> result(ResultCode code, T data) {
        R<T> r = new R<>();
        r.code = code.getCode();
        r.message = code.getMessage();
        r.data = data;
        return r;
    }
}