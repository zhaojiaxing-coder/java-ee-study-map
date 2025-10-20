package com.aura.springbook.service.impl;

import com.aura.springbook.mapper.UserMapper;
import com.aura.springbook.model.User;
import com.aura.springbook.service.UserService;
import com.aura.springbook.common.util.PasswordUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public Long register(User user) {
        // 检查用户名是否已存在
        if (isUsernameExists(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 密码加密
        user.setPassword(PasswordUtil.encrypt(user.getPassword()));
        
        // 保存用户
        userMapper.insert(user);
        return user.getId();
    }
    
    @Override
    public User login(String username, String password) {
        // 根据用户名查询用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User user = userMapper.selectOne(queryWrapper);
        
        // 验证用户是否存在以及密码是否正确
        if (user != null && PasswordUtil.verify(password, user.getPassword())) {
            return user;
        }
        
        return null;
    }
    
    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }
    
    @Override
    public boolean updateUserInfo(Long id, User user) {
        User existingUser = userMapper.selectById(id);
        if (existingUser == null) {
            return false;
        }
        
        // 只更新允许修改的字段
        if (user.getRealName() != null) {
            existingUser.setRealName(user.getRealName());
        }
        if (user.getPhone() != null) {
            existingUser.setPhone(user.getPhone());
        }
        
        return userMapper.updateById(existingUser) > 0;
    }
    
    @Override
    public boolean isUsernameExists(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return userMapper.selectCount(queryWrapper) > 0;
    }
    
    @Override
    public boolean changePassword(Long id, String newPassword) {
        User user = userMapper.selectById(id);
        if (user == null) {
            return false;
        }
        
        // 验证新密码是否与旧密码相同
        if (PasswordUtil.verify(newPassword, user.getPassword())) {
            return false; // 新密码与旧密码相同
        }
        
        // 更新密码
        user.setPassword(PasswordUtil.encrypt(newPassword));
        return userMapper.updateById(user) > 0;
    }
}