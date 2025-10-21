package com.aura.springbook.model;

import com.aura.springbook.common.enums.UserRoleEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 对应数据库表：user
 */
@Data
@TableName("user")
public class User {
    
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 用户名（登录名）
     */
    @TableField("username")
    private String username;
    
    /**
     * 密码（建议加密存储）
     */
    @TableField("password")
    private String password;
    
    /**
     * 真实姓名
     */
    @TableField("real_name")
    private String realName;
    
    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;
    
    /**
     * 用户角色（USER-普通用户，ADMIN-管理员）
     */
    @TableField("role")
    private String role = UserRoleEnum.USER.getCode();
    
    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    /**
     * 获取用户角色枚举
     * @return 用户角色枚举
     */
    public UserRoleEnum getRoleEnum() {
        try {
            return UserRoleEnum.fromCode(this.role);
        } catch (IllegalArgumentException e) {
            return UserRoleEnum.USER;
        }
    }
    
    /**
     * 设置用户角色
     * @param roleEnum 用户角色枚举
     */
    public void setRoleEnum(UserRoleEnum roleEnum) {
        this.role = roleEnum.getCode();
    }
    
    /**
     * 判断是否为管理员
     * @return 是否为管理员
     */
    public boolean isAdmin() {
        return UserRoleEnum.ADMIN.getCode().equals(this.role);
    }
}