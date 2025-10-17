package com.aura.blog.common.advice;

import com.aura.blog.common.Result;
import com.aura.blog.common.exception.BlogException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.ArrayList;
import java.util.List;

/**
 * 全局异常处理器
 * 使用 @ControllerAdvice注解统一处理控制器层的异常
 */
@ResponseBody
@Slf4j
@ControllerAdvice
public class ExceptionAdvice {
    /**
     * 处理通用异常
     *
     * @param e 异常对象
     * @return 错误响应结果
     */
    @ExceptionHandler
    public Result error(Exception e) {
        log.error("发生异常, e:", e);
        return Result.error(e.getMessage());
    }

    /**
     * 处理博客自定义异常
     *
     * @param e 博客异常对象
     * @return 错误响应结果
     */
    @ExceptionHandler
    public Result error(BlogException e) {
        log.error("发生异常, e:", e);
        return Result.error(e.getMessage());
    }

    /**
     * 处理 HandlerMethodValidationException异常
     *
     * @param e HandlerMethodValidationException异常对象
     * @return 错误响应结果
     */
    @ExceptionHandler
    public Result error(HandlerMethodValidationException e) {
        log.error("发生异常, e:", e);
        List<String> errors = new ArrayList<>();
        e.getAllErrors().forEach(error ->
                errors.add(error.getDefaultMessage()));
        return Result.error(errors.toString());
    }

    /**
     * 处理方法参数验证异常
     *
     * @param e 方法参数验证异常对象
     * @return 错误响应结果
     */
    //    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler
    public Result error(MethodArgumentNotValidException e) {
        log.error("发生异常, e:", e);
        return Result.error(e.getBindingResult().getFieldError().getDefaultMessage());
    }


}
