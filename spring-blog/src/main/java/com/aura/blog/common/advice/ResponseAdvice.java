package com.aura.blog.common.advice;

import com.aura.blog.common.Result;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


/**
 * 全局响应结果处理器
 * 统一封装接口返回结果
 */
@ControllerAdvice
public class ResponseAdvice implements ResponseBodyAdvice {

    /**
     * JSON对象映射器
     */
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 判断是否支持该返回类型
     *
     * @param returnType    方法参数
     * @param converterType 转换器类型
     * @return true表示支持，false表示不支持
     */
    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        // 只对带有 @ResponseBody 注解的方法或在 @RestController 类中的方法应用
        return AnnotatedElementUtils.hasAnnotation(returnType.getContainingClass(), RestController.class) ||
                returnType.hasMethodAnnotation(ResponseBody.class);
    }

    /**
     * 在响应体写入之前进行处理
     *
     * @param body                  响应体内容
     * @param returnType            方法参数
     * @param selectedContentType   选择的内容类型
     * @param selectedConverterType 选择的转换器类型
     * @param request               服务器HTTP请求
     * @param response              服务器HTTP响应
     * @return 处理后的响应体
     */
    @SneakyThrows
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        // 如果已经是Result类型，直接返回
        String path = request.getURI().getPath();

        // 放行swagger
        if (path.startsWith("/v3/api-docs") || path.startsWith("/swagger-ui") || path.startsWith("/swagger-resources")) {
            return body;
        }

        if (body instanceof Result<?>) {
            return body;
        }

        // 如果是字符串类型，转换为JSON字符串并封装
        if (body instanceof String) {
            return objectMapper.writeValueAsString(Result.ok(body));
        }

        // 其他类型直接封装为Result对象
        return Result.ok(body);
    }
}