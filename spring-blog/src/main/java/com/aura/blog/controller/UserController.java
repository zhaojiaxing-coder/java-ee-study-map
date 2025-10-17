package com.aura.blog.controller;

import com.aura.blog.pojo.request.UserLoginRequest;
import com.aura.blog.pojo.response.UserInfoResponse;
import com.aura.blog.pojo.response.UserLoginResponse;
import com.aura.blog.service.UserService;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource(name = "userServiceImpl")
    private UserService userService;

    /**
     * 用户登录接口
     * 
     * @param loginRequest 用户登录请求对象，包含用户名和密码
     * @return 用户登录响应对象，包含用户信息和认证令牌
     * @PostMapping: 映射POST请求到 /user/login
     * @Validated: 启用参数验证
     * @RequestBody: 将请求体中的JSON数据绑定到Java对象
     */
    @PostMapping("/login")
    public UserLoginResponse login(@Validated @RequestBody UserLoginRequest loginRequest) {
        log.info("用户登录, userName: {}", loginRequest.getUserName());
        return userService.check(loginRequest);
    }

    /**
     * 获取用户信息
     * 
     * @param userId 用户ID，不能为空
     * @return 用户信息响应对象
     * @GetMapping: 映射GET请求到 /user/getUserInfo
     * @NotNull: 参数验证注解，确保userId不为空
     */
    @GetMapping("/getUserInfo")
    public UserInfoResponse getUserInfo(@NotNull Integer userId) {
        log.info("获取用户信息, userId:{}", userId);
        return userService.getUserInfo(userId);
    }

    /**
     * 获取博客的作者信息
     * 
     * @param blogId 博客ID，不能为空
     * @return 博客作者的信息响应对象
     * @GetMapping: 映射GET请求到 /user/getAuthorInfo
     * @NotNull: 参数验证注解，确保blogId不为空
     */
    @GetMapping("/getAuthorInfo")
    public UserInfoResponse getAuthorInfo(@NotNull Integer blogId) {
        log.info("获取博客的作者信息, blogId:" + blogId);
        return userService.getAuthorInfo(blogId);

    }
}
