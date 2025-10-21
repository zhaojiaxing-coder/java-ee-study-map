package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.util.ApiResponseUtil;
import com.aura.springbook.model.User;
import com.aura.springbook.model.request.ChangePasswordRequest;
import com.aura.springbook.model.request.UserLoginRequest;
import com.aura.springbook.model.request.UserRegisterRequest;
import com.aura.springbook.model.request.UserUpdateRequest;
import com.aura.springbook.model.vo.UserVO;
import com.aura.springbook.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户接口", description = "用户相关操作接口")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    @Autowired
    private UserService userService;
    
    /**
     * 用户注册
     */
    @PostMapping
    @Operation(summary = "用户注册", description = "普通用户注册账户")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "注册成功", 
            content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = R.class))),
        @ApiResponse(responseCode = "400", description = "用户已存在"),
        @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<Map<String, Object>> register(@RequestBody UserRegisterRequest registerRequest) {
        User user = new User();
        BeanUtils.copyProperties(registerRequest, user);
        
        try {
            Long userId = userService.register(user);
            Map<String, Object> data = new HashMap<>();
            data.put("id", userId);
            return ApiResponseUtil.success(data);
        } catch (Exception e) {
            logger.error("用户注册失败：{}", e.getMessage(), e);
            return ApiResponseUtil.fail(com.aura.springbook.exception.ResultCode.USER_EXIST, e.getMessage());
        }
    }
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录系统")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "登录成功"),
        @ApiResponse(responseCode = "401", description = "登录失败")
    })
    public R<Map<String, Object>> login(@RequestBody UserLoginRequest loginRequest, HttpServletRequest request) {
        User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        if (user != null) {
            // 将用户信息存储在session中
            HttpSession session = request.getSession();
            session.setAttribute("userId", user.getId());
            
            Map<String, Object> data = new HashMap<>();
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("realName", user.getRealName());
            data.put("phone", user.getPhone());
            data.put("role", user.getRole()); // 添加角色信息
            return ApiResponseUtil.success(data);
        } else {
            return ApiResponseUtil.fail(com.aura.springbook.exception.ResultCode.LOGIN_FAIL);
        }
    }
    
    /**
     * 查询个人信息
     */
    @GetMapping("/{id}")
    @Operation(summary = "查询个人信息", description = "根据用户ID查询个人信息")
    @Parameter(name = "id", description = "用户ID", required = true)
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功"),
        @ApiResponse(responseCode = "404", description = "用户不存在")
    })
    public R<UserVO> getUserInfo(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            UserVO userVO = UserVO.fromUser(user);
            return ApiResponseUtil.success(userVO);
        } else {
            return ApiResponseUtil.notFound();
        }
    }
    
    /**
     * 修改个人信息
     */
    @PutMapping("/{id}")
    @Operation(summary = "修改个人信息", description = "修改用户个人信息")
    @Parameters({
        @Parameter(name = "id", description = "用户ID", required = true),
        @Parameter(name = "updateRequest", description = "用户信息更新请求", required = true)
    })
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "修改成功"),
        @ApiResponse(responseCode = "404", description = "用户不存在")
    })
    public R<String> updateUserInfo(@PathVariable Long id, @RequestBody UserUpdateRequest updateRequest) {
        User user = new User();
        BeanUtils.copyProperties(updateRequest, user);
        
        boolean result = userService.updateUserInfo(id, user);
        if (result) {
            return ApiResponseUtil.success("修改成功");
        } else {
            return ApiResponseUtil.notFound();
        }
    }
    
    /**
     * 修改密码
     */
    @PutMapping("/{id}/password")
    @Operation(summary = "修改密码", description = "修改用户登录密码")
    @Parameters({
        @Parameter(name = "id", description = "用户ID", required = true),
        @Parameter(name = "changePasswordRequest", description = "密码修改请求", required = true)
    })
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "密码修改成功"),
        @ApiResponse(responseCode = "400", description = "新密码与旧密码相同")
    })
    public R<String> changePassword(@PathVariable Long id, @RequestBody ChangePasswordRequest changePasswordRequest) {
        boolean result = userService.changePassword(id, changePasswordRequest.getNewPassword());
        if (result) {
            return ApiResponseUtil.success("密码修改成功");
        } else {
            return ApiResponseUtil.fail(com.aura.springbook.exception.ResultCode.PARAM_ERROR, "新密码与旧密码相同");
        }
    }
    
    /**
     * 检查用户是否为管理员
     */
    @GetMapping("/{id}/admin")
    @Operation(summary = "检查用户是否为管理员", description = "根据用户ID检查是否为管理员")
    @Parameter(name = "id", description = "用户ID", required = true)
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功")
    })
    public R<Boolean> isAdmin(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ApiResponseUtil.success(user.isAdmin());
        } else {
            return ApiResponseUtil.notFound();
        }
    }
    
    /**
     * 检查当前登录用户是否为管理员
     */
    @GetMapping("/current/admin")
    @Operation(summary = "检查当前用户是否为管理员", description = "检查当前登录用户是否为管理员")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "查询成功")
    })
    public R<Boolean> isCurrentAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return ApiResponseUtil.success(false);
        }
        
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ApiResponseUtil.success(false);
        }
        
        User user = userService.getUserById(userId);
        return ApiResponseUtil.success(user != null && user.isAdmin());
    }
}