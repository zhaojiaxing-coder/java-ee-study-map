package com.aura.blog.common.util;

import com.aura.blog.dto.request.AddBlogRequest;
import com.aura.blog.dto.request.UpdateBlogRequest;
import com.aura.blog.dto.response.BlogInfoResponse;
import com.aura.blog.dto.response.UserInfoResponse;
import com.aura.blog.entity.Blog;
import com.aura.blog.entity.User;
import org.springframework.beans.BeanUtils;

public class BeanTransUtils {
    /**
     * 将BlogInfo对象转换为BlogInfoResponse对象
     * 
     * @param blog 博客信息对象
     * @return 博客信息响应对象
     */
    public static BlogInfoResponse trans(Blog blog){
        BlogInfoResponse response = new BlogInfoResponse();
        BeanUtils.copyProperties(blog, response);
        return response;
    }

    /**
     * 将UserInfo对象转换为UserInfoResponse对象
     * 
     * @param user 用户信息对象
     * @return 用户信息响应对象
     */
    public static UserInfoResponse transUser(User user){
        UserInfoResponse response = new UserInfoResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }

    /**
     * 将AddBlogRequest对象转换为BlogInfo对象
     * 
     * @param blogRequest 添加博客请求对象
     * @return 博客信息对象
     */
    public static Blog transBlogInfo(AddBlogRequest blogRequest){
        Blog response = new Blog();
        BeanUtils.copyProperties(blogRequest, response);
        return response;
    }

    /**
     * 将UpdateBlogRequest对象转换为BlogInfo对象
     * 
     * @param blogRequest 更新博客请求对象
     * @return 博客信息对象
     */
    public static Blog transBlogInfo(UpdateBlogRequest blogRequest){
        Blog response = new Blog();
        BeanUtils.copyProperties(blogRequest, response);
        return response;
    }


}
