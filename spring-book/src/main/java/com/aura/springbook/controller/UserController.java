package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.model.User;
import com.aura.springbook.model.request.ChangePasswordRequest;
import com.aura.springbook.model.request.UserLoginRequest;
import com.aura.springbook.model.request.UserRegisterRequest;
import com.aura.springbook.model.request.UserUpdateRequest;
import com.aura.springbook.model.vo.UserVO;
import com.aura.springbook.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 用户注册
     */
    @PostMapping
    public R<Map<String, Object>> register(@RequestBody UserRegisterRequest registerRequest) {
        User user = new User();
        BeanUtils.copyProperties(registerRequest, user);
        
        try {
            Long userId = userService.register(user);
            Map<String, Object> data = new HashMap<>();
            data.put("id", userId);
            return ResponseUtil.success(data);
        } catch (Exception e) {
            return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.USER_EXIST, e.getMessage());
        }
    }
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public R<Map<String, Object>> login(@RequestBody UserLoginRequest loginRequest) {
        User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        if (user != null) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("realName", user.getRealName());
            data.put("phone", user.getPhone());
            return ResponseUtil.success(data);
        } else {
            return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.LOGIN_FAIL);
        }
    }
    
    /**
     * 查询个人信息
     */
    @GetMapping("/{id}")
    public R<UserVO> getUserInfo(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            UserVO userVO = UserVO.fromUser(user);
            return ResponseUtil.success(userVO);
        } else {
            return ResponseUtil.notFound();
        }
    }
    
    /**
     * 修改个人信息
     */
    @PutMapping("/{id}")
    public R<String> updateUserInfo(@PathVariable Long id, @RequestBody UserUpdateRequest updateRequest) {
        User user = new User();
        BeanUtils.copyProperties(updateRequest, user);
        
        boolean result = userService.updateUserInfo(id, user);
        if (result) {
            return ResponseUtil.success("修改成功");
        } else {
            return ResponseUtil.notFound();
        }
    }
    
    /**
     * 修改密码
     */
    @PutMapping("/{id}/password")
    public R<String> changePassword(@PathVariable Long id, @RequestBody ChangePasswordRequest changePasswordRequest) {
        boolean result = userService.changePassword(id, changePasswordRequest.getNewPassword());
        if (result) {
            return ResponseUtil.success("密码修改成功");
        } else {
            return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.PARAM_ERROR, "新密码与旧密码相同");
        }
    }
}