package com.aura.blog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 博客信息实体类
 * 对应数据库中的blog_info表
 */
@Data
@Schema(description = "博客信息实体类")
public class BlogInfo {
    /**
     * 博客ID，使用数据库自增策略
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "博客ID")
    private Integer id;

    /**
     * 博客标题
     */
    @Schema(description = "博客标题")
    private String title;

    /**
     * 博客内容
     */
    @Schema(description = "博客内容")
    private String content;

    /**
     * 用户ID，关联用户表
     */
    @Schema(description = "用户ID")
    private Integer userId;

    /**
     * 删除标志：0-未删除，1-已删除
     */
    @Schema(description = "删除标志：0-未删除，1-已删除")
    private Integer deleteFlag;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private Date updateTime;
}