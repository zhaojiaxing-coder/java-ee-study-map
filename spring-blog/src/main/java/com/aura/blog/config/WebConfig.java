package com.aura.blog.config;

import com.aura.blog.common.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Web配置类
 * 配置拦截器、资源处理器等Web相关组件
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    /**
     * 过滤路径列表（无需拦截/校验的路径）
     */
    List<String> excludePath = List.of(
            // 业务接口
             "/user/login",              // 用户登录接口
            "/error",                   // 错误页面
            "/csrf",                    // CSRF保护端点

            // 静态资源
            "/**/*.html",               // 所有HTML页面
            "/**/*.ico",                // 网站图标
            "/favicon.ico",             // 网站图标
            "/pic/**",                  // 图片资源
            "/js/**",                   // JavaScript资源
            "/css/**",                  // CSS样式资源
            "/blog-editormd/**",        // EditorMD编辑器资源
            "/webjars/**",              // Webjars静态资源

            // API文档相关（Swagger + Knife4j）
            "/doc.html",                // Knife4j文档首页
            "/v3*/**",                  // OpenAPI 3规范文档
            "/v3/**",                   // OpenAPI扩展路径
            "/webjars/**",
            "/swagger-ui/**",           // Swagger UI资源
            "/swagger-resources/**",    // Swagger资源
            "/swagger*/**",             // Swagger扩展路径
            "/knife4j/**"               // Knife4j相关资源
    );


    /**
     * 添加拦截器
     *
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")            // 拦截所有路径
                .excludePathPatterns(excludePath); // 排除不需要拦截的路径
    }

}