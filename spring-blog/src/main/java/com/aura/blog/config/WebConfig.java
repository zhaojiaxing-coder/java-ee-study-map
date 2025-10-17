package com.aura.blog.config;

import com.aura.blog.common.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Web配置类
 * 配置拦截器、资源处理器等Web相关组件
 * 
 * @Configuration: 标记该类为配置类
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    /** 不需要登录验证的路径列表 */
    List<String> excludePath = List.of(
            "/user/login",           // 用户登录接口
            "/**/**.html",           // 所有HTML页面
            "/pic/**",               // 图片资源
            "/js/**",                // JavaScript资源
            "/css/**",               // CSS样式资源
            "/blog-editormd/**",     // EditorMD编辑器资源
            "/**/*.ico"              // 网站图标
    );

    /**
     * 添加拦截器
     * 
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")           // 拦截所有路径
                .excludePathPatterns(excludePath); // 排除不需要拦截的路径
    }

}
