package com.aura.springbook.model.vo;

import com.aura.springbook.model.User;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息VO类（不包含密码字段）
 */
@Data
public class UserVO {
    /**
     * 主键
     */
    private Long id;
    
    /**
     * 用户名（登录名）
     */
    private String username;
    
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 从User实体转换为UserVO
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