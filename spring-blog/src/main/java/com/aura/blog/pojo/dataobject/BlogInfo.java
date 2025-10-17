package com.aura.blog.pojo.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 博客信息实体类
 * 对应数据库中的blog_info表
 */
@Data
public class BlogInfo {
    /**
     * 博客ID，使用数据库自增策略
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 博客标题
     */
    private String title;

    /**
     * 博客内容
     */
    private String content;

    /**
     * 用户ID，关联用户表
     */
    private Integer userId;

    /**
     * 删除标志：0-未删除，1-已删除
     */
    private Integer deleteFlag;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
