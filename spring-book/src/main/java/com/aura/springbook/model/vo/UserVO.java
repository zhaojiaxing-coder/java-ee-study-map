package com.aura.springbook.model.vo;

import com.aura.springbook.model.User;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息VO类（不包含密码字段）
 * 
 * 用于用户信息展示的视图对象，不包含敏感信息如密码
 * 包含了前端展示用户信息所需的关键字段
 * 
 * 字段说明：
 * - id: 用户ID
 * - username: 用户名
 * - realName: 真实姓名
 * - phone: 联系电话
 * - createTime: 创建时间
 * - updateTime: 更新时间
 */
@Data
public class UserVO {
    /**
     * 主键
     * 
     * 用户的唯一标识
     */
    private Long id;
    
    /**
     * 用户名（登录名）
     * 
     * 用户登录时使用的唯一标识
     */
    private String username;
    
    /**
     * 真实姓名
     * 
     * 用户的真实姓名信息
     */
    private String realName;
    
    /**
     * 联系电话
     * 
     * 用户的联系电话
     */
    private String phone;
    
    /**
     * 创建时间
     * 
     * 用户账户的创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     * 
     * 用户信息的最后更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 从User实体转换为UserVO
     * 
     * 将User实体对象转换为UserVO视图对象，排除密码等敏感信息
     * 
     * @param user User实体
     * @return UserVO对象
     */
    public static UserVO fromUser(User user) {
        UserVO userVO = new UserVO();
        userVO.setId(user.getId());
        userVO.setUsername(user.getUsername());
        userVO.setRealName(user.getRealName());
        userVO.setPhone(user.getPhone());
        userVO.setCreateTime(user.getCreateTime());
        userVO.setUpdateTime(user.getUpdateTime());
        return userVO;
    }
}