package com.aura.blog.service;


import com.aura.blog.dto.request.UserLoginRequest;
import com.aura.blog.dto.response.UserInfoResponse;
import com.aura.blog.dto.response.UserLoginResponse;
import com.aura.blog.entity.UserInfo;

import java.util.List;

public interface UserService {
    UserLoginResponse check(UserLoginRequest loginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);
    
    /**
     * 获取所有用户列表
     * 
     * @return 用户信息响应列表
     */
    List<UserInfoResponse> getAllUsers();
    
    /**
     * 根据用户ID获取用户详情
     * 
     * @param userId 用户ID
     * @return 用户信息响应对象
     */
    UserInfoResponse getUserDetail(Integer userId);
    
    /**
     * 创建新用户
     * 
     * @param userInfo 用户实体对象
     * @return 是否创建成功
     */
    Boolean createUser(UserInfo userInfo);
    
    /**
     * 更新用户信息
     * 
     * @param userInfo 用户实体对象
     * @return 是否更新成功
     */
    Boolean updateUser(UserInfo userInfo);
    
    /**
     * 删除用户（逻辑删除）
     * 
     * @param userId 用户ID
     * @return 是否删除成功
     */
    Boolean deleteUser(Integer userId);
}