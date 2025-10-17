package com.aura.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.aura.blog.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserInfoMapper extends BaseMapper<User> {
}
