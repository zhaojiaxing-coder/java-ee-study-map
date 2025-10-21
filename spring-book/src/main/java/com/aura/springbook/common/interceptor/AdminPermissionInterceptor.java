package com.aura.springbook.common.interceptor;

import com.aura.springbook.common.annotation.AdminRequired;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.exception.ResultCode;
import com.aura.springbook.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 管理员权限检查拦截器
 * 拦截带有 @AdminRequired 注解的接口请求，进行权限验证
 */
@Component
public class AdminPermissionInterceptor implements HandlerInterceptor {

    @Autowired
    private UserService userService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 只处理方法级别的请求
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        
        // 检查是否有 @AdminRequired 注解
        AdminRequired adminRequired = handlerMethod.getMethodAnnotation(AdminRequired.class);
        if (adminRequired == null) {
            adminRequired = handlerMethod.getBeanType().getAnnotation(AdminRequired.class);
        }
        
        // 如果没有注解，直接放行
        if (adminRequired == null) {
            return true;
        }
        
        // 检查用户权限
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            ResponseUtil.fail(ResultCode.NOT_LOGIN).toString();
            return false;
        }
        
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            ResponseUtil.fail(ResultCode.NOT_LOGIN).toString();
            return false;
        }
        
        // 检查用户是否为管理员
        if (!userService.getUserById(userId).isAdmin()) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            ResponseUtil.fail(ResultCode.NO_AUTH, "权限不足，只有管理员才能执行此操作").toString();
            return false;
        }
        
        return true;
    }
}