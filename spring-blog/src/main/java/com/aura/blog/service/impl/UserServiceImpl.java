package com.aura.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.aura.blog.common.constant.Constants;
import com.aura.blog.common.exception.BlogException;
import com.aura.blog.common.util.BeanTransUtils;
import com.aura.blog.common.util.JwtUtils;
import com.aura.blog.common.util.Md5Utils;
import com.aura.blog.mapper.UserInfoMapper;
import com.aura.blog.pojo.dataobject.BlogInfo;
import com.aura.blog.pojo.dataobject.UserInfo;
import com.aura.blog.pojo.request.UserLoginRequest;
import com.aura.blog.pojo.response.UserInfoResponse;
import com.aura.blog.pojo.response.UserLoginResponse;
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
        UserInfo userInfo = selectUserInfoByName(loginRequest.getUserName());
        if (userInfo==null){
            //用户不存在
            throw new BlogException("用户不存在");
        }
//        if (!loginRequest.getPassword().equals(userInfo.getPassword())){
//            //密码不正确
//            throw new BlogException("密码不正确");
//        }
        if (!Md5Utils.verify(loginRequest.getPassword(), userInfo.getPassword())){
            //密码不正确
            throw new BlogException("密码不正确");
        }
        //密码正确
        Map<String, Object> map = new HashMap<>();
        map.put("id", userInfo.getId());
        map.put("name", userInfo.getUserName());
        String token = JwtUtils.genJwt(map);
        return new UserLoginResponse(userInfo.getId(), token);
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        return BeanTransUtils.transUser(selectUserInfoById(userId));
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        BlogInfo blogInfo = blogService.getBlogInfo(blogId);
        if (blogInfo==null){
            throw new BlogException("博客不存在");
        }
        return BeanTransUtils.transUser(selectUserInfoById(blogInfo.getUserId()));
    }

    public UserInfo selectUserInfoByName(String userName){
        return userInfoMapper.selectOne(
                new LambdaQueryWrapper<UserInfo>()
                        .eq(UserInfo::getUserName, userName)
                        .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE)
        );
    }

    public UserInfo selectUserInfoById(Integer userId){
        return userInfoMapper.selectOne(
                new LambdaQueryWrapper<UserInfo>()
                        .eq(UserInfo::getId, userId)
                        .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE)
        );
    }
}
