package com.aura.springbook.common.util;

import com.aura.springbook.model.User;
import com.aura.springbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 权限检查工具类
 */
@Component
public class PermissionUtil {
    
    @Autowired
    private UserService userService;
    
    /**
     * 检查用户是否为管理员
     * @param userId 用户ID
     * @return 是否为管理员
     */
    public boolean isAdmin(Long userId) {
        User user = userService.getUserById(userId);
        return user != null && user.isAdmin();
    }
    
    /**
     * 检查用户是否为普通用户
     * @param userId 用户ID
     * @return 是否为普通用户
     */
    public boolean isUser(Long userId) {
        User user = userService.getUserById(userId);
        return user != null && !user.isAdmin();
    }
}