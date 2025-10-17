package com.aura.blog.service;


import com.aura.blog.dto.request.UserLoginRequest;
import com.aura.blog.dto.response.UserInfoResponse;
import com.aura.blog.dto.response.UserLoginResponse;

public interface UserService {
    UserLoginResponse check(UserLoginRequest loginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);
}
