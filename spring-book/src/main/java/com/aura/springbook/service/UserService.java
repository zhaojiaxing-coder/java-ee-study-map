package com.aura.springbook.service;

import com.aura.springbook.model.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    
    /**
     * 用户注册
     * @param user 用户信息
     * @return 注册成功的用户ID
     */
    Long register(User user);
    
    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录成功的用户信息
     */
    User login(String username, String password);
    
    /**
     * 根据ID查询用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    User getUserById(Long id);
    
    /**
     * 更新用户信息
     * @param id 用户ID
     * @param user 更新的用户信息
     * @return 是否更新成功
     */
    boolean updateUserInfo(Long id, User user);
    
    /**
     * 检查用户名是否存在
     * @param username 用户名
     * @return 是否存在
     */
    boolean isUsernameExists(String username);
    
    /**
     * 修改用户密码
     * @param id 用户ID
     * @param newPassword 新密码
     * @return 是否修改成功，如果新密码与旧密码相同则返回false
     */
    boolean changePassword(Long id, String newPassword);
}