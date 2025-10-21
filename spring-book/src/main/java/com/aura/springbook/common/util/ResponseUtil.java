package com.aura.springbook.common.util;

import com.aura.springbook.common.R;
import com.aura.springbook.common.exception.ResultCode;

/**
 * 响应工具类
 * <p>
 * 提供统一的API响应构建方法，确保响应格式的一致性
 * 所有控制器都应该使用此类来构建响应对象
 * <p>
 * 响应格式遵循标准结构：
 * {
 * "code": 状态码,
 * "message": 提示信息,
 * "data": 响应数据
 * }
 */
public class ResponseUtil {

    /**
     * 创建成功响应
     * <p>
     * 构建包含数据的成功响应对象
     *
     * @param data 响应数据
     * @param <T>  数据类型
     * @return 响应对象
     */
    public static <T> R<T> success(T data) {
        return R.ok(data);
    }

    /**
     * 创建成功响应（无数据）
     * <p>
     * 构建不包含数据的成功响应对象
     *
     * @return 响应对象
     */
    public static <T> R<T> success() {
        return R.ok();
    }

    /**
     * 创建失败响应
     * <p>
     * 构建使用预定义错误码的失败响应对象
     *
     * @param code 错误码枚举
     * @param <T>  数据类型
     * @return 响应对象
     */
    public static <T> R<T> fail(ResultCode code) {
        return R.fail(code);
    }

    /**
     * 创建失败响应（自定义消息）
     * <p>
     * 构建使用预定义错误码和自定义消息的失败响应对象
     *
     * @param code    错误码枚举
     * @param message 自定义错误消息
     * @param <T>     数据类型
     * @return 响应对象
     */
    public static <T> R<T> fail(ResultCode code, String message) {
        return R.fail(code, message);
    }

    /**
     * 创建参数错误响应
     * <p>
     * 构建参数错误的响应对象，使用PARAM_ERROR错误码
     *
     * @param message 错误消息
     * @param <T>     数据类型
     * @return 响应对象
     */
    public static <T> R<T> paramError(String message) {
        return R.fail(ResultCode.PARAM_ERROR, message);
    }

    /**
     * 创建资源不存在响应
     * <p>
     * 构建资源不存在的响应对象，使用RESOURCE_NOT_FOUND错误码
     *
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> R<T> notFound() {
        return R.fail(ResultCode.RESOURCE_NOT_FOUND);
    }

    /**
     * 构建操作结果响应
     * <p>
     * 根据操作成功与否返回相应的响应
     *
     * @param success         是否成功
     * @param successMessage  成功消息
     * @param failMessage     失败消息
     * @return 响应对象
     */
    public static R<String> operationResult(boolean success, String successMessage, String failMessage) {
        if (success) {
            return success(successMessage);
        } else {
            return fail(ResultCode.SYSTEM_ERROR, failMessage);
        }
    }

    /**
     * 构建带异常信息的失败响应
     * <p>
     * 构建包含异常详细信息的失败响应对象
     *
     * @param code 错误码枚举
     * @param e    异常对象
     * @param <T>  数据类型
     * @return 响应对象
     */
    public static <T> R<T> failWithException(ResultCode code, Exception e) {
        return fail(code, code.getMessage() + "：" + e.getMessage());
    }
}