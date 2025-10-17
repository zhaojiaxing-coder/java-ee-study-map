package com.aura.blog.service;

import com.aura.blog.pojo.request.UserLoginRequest;
import com.aura.blog.pojo.response.UserInfoResponse;
import com.aura.blog.pojo.response.UserLoginResponse;

public interface UserService {
    UserLoginResponse check(UserLoginRequest loginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);
}
