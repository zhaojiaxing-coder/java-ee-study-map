package com.aura.springbook.common.util;

import com.aura.springbook.common.R;
import com.aura.springbook.exception.ResultCode;

/**
 * API响应工具类
 * 提供统一的响应构建方法，减少重复代码
 */
public class ApiResponseUtil {

    /**
     * 构建成功响应
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> success(T data) {
        return ResponseUtil.success(data);
    }

    /**
     * 构建成功响应（无数据）
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> success() {
        return ResponseUtil.success();
    }

    /**
     * 构建失败响应
     * @param code 错误码
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> fail(ResultCode code) {
        return ResponseUtil.fail(code);
    }

    /**
     * 构建失败响应（自定义消息）
     * @param code 错误码
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> fail(ResultCode code, String message) {
        return ResponseUtil.fail(code, message);
    }

    /**
     * 构建参数错误响应
     * @param message 错误消息
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> paramError(String message) {
        return ResponseUtil.paramError(message);
    }

    /**
     * 构建资源不存在响应
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> notFound() {
        return ResponseUtil.notFound();
    }

    /**
     * 构建操作结果响应
     * @param success 是否成功
     * @param successMessage 成功消息
     * @param failMessage 失败消息
     * @return 响应对象
     */
    public static R<String> operationResult(boolean success, String successMessage, String failMessage) {
        if (success) {
            return ResponseUtil.success(successMessage);
        } else {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, failMessage);
        }
    }

    /**
     * 构建带异常信息的失败响应
     * @param code 错误码
     * @param e 异常对象
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> failWithException(ResultCode code, Exception e) {
        return ResponseUtil.fail(code, code.getMessage() + "：" + e.getMessage());
    }
}