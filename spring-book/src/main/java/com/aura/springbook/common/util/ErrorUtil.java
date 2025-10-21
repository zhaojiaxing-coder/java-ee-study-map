package com.aura.springbook.common.util;

import com.aura.springbook.common.R;
import com.aura.springbook.common.exception.ResultCode;
import org.slf4j.Logger;

/**
 * 错误处理工具类
 * 提供统一的错误处理和日志记录方法
 */
public class ErrorUtil {

    /**
     * 处理业务异常并记录日志
     * @param logger 日志记录器
     * @param e 异常对象
     * @param operation 操作描述
     * @param <T> 返回类型
     * @return 错误响应
     */
    public static <T> R<T> handleException(Logger logger, Exception e, String operation) {
        logger.error("{}失败：{}", operation, e.getMessage(), e);
        return R.fail(ResultCode.SYSTEM_ERROR, operation + "失败：" + e.getMessage());
    }

    /**
     * 处理业务异常并记录日志（自定义错误码）
     * @param logger 日志记录器
     * @param e 异常对象
     * @param code 错误码
     * @param operation 操作描述
     * @param <T> 返回类型
     * @return 错误响应
     */
    public static <T> R<T> handleException(Logger logger, Exception e, ResultCode code, String operation) {
        logger.error("{}失败：{}", operation, e.getMessage(), e);
        return R.fail(code, operation + "失败：" + e.getMessage());
    }

    /**
     * 记录警告信息
     * @param logger 日志记录器
     * @param message 警告信息
     */
    public static void logWarning(Logger logger, String message) {
        logger.warn(message);
    }

    /**
     * 记录调试信息
     * @param logger 日志记录器
     * @param message 调试信息
     */
    public static void logDebug(Logger logger, String message) {
        logger.debug(message);
    }

    /**
     * 记录信息性日志
     * @param logger 日志记录器
     * @param message 信息
     */
    public static void logInfo(Logger logger, String message) {
        logger.info(message);
    }
}