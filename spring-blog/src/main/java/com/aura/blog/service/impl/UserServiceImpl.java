package com.aura.blog.service.impl;

import com.aura.blog.dto.request.UserLoginRequest;
import com.aura.blog.dto.response.UserInfoResponse;
import com.aura.blog.dto.response.UserLoginResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.aura.blog.common.constant.Constants;
import com.aura.blog.common.exception.BlogException;
import com.aura.blog.common.util.BeanTransUtils;
import com.aura.blog.common.util.JwtUtils;
import com.aura.blog.common.util.Md5Utils;
import com.aura.blog.mapper.UserInfoMapper;
import com.aura.blog.entity.Blog;
import com.aura.blog.entity.User;
import com.aura.blog.service.BlogService;
import com.aura.blog.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Resource(name = "userInfoMapper")
    private UserInfoMapper userInfoMapper;

    @Resource(name = "blogServiceImpl")
    private BlogService blogService;

    @Override
    public UserLoginResponse check(UserLoginRequest loginRequest) {
        /**
         * 1. 判断密码是否正确
         * 2. 如果正确, 返回token
         */
        User user = selectUserInfoByName(loginRequest.getUserName());
        if (user ==null){
            //用户不存在
            throw new BlogException("用户不存在");
        }
//        if (!loginRequest.getPassword().equals(userInfo.getPassword())){
//            //密码不正确
//            throw new BlogException("密码不正确");
//        }
        if (!Md5Utils.verify(loginRequest.getPassword(), user.getPassword())){
            //密码不正确
            throw new BlogException("密码不正确");
        }
        //密码正确
        Map<String, Object> map = new HashMap<>();
        map.put("id", user.getId());
        map.put("name", user.getUserName());
        String token = JwtUtils.genJwt(map);
        return new UserLoginResponse(user.getId(), token);
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        return BeanTransUtils.transUser(selectUserInfoById(userId));
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        Blog blog = blogService.getBlogInfo(blogId);
        if (blog ==null){
            throw new BlogException("博客不存在");
        }
        return BeanTransUtils.transUser(selectUserInfoById(blog.getUserId()));
    }

    public User selectUserInfoByName(String userName){
        return userInfoMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUserName, userName)
                        .eq(User::getDeleteFlag, Constants.NOT_DELETE)
        );
    }

    public User selectUserInfoById(Integer userId){
        return userInfoMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getId, userId)
                        .eq(User::getDeleteFlag, Constants.NOT_DELETE)
        );
    }
}
