package com.aura.springbook.mapper;

import com.aura.springbook.model.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 用户 Mapper接口
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供基本的CRUD操作
 * <p>
 * 提供以下功能：
 * 1. 基本的增删改查操作（继承自BaseMapper）
 */
public interface UserMapper extends BaseMapper<User> {
}