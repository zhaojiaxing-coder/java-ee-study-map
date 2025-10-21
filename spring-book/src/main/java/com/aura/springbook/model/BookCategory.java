package com.aura.springbook.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 图书分类实体类
 * 
 * 对应数据库表：book_category
 * 
 * 字段说明：
 * - id: 主键，自增
 * - name: 分类名称
 * - description: 分类描述
 * - createTime: 创建时间，自动填充
 * - updateTime: 更新时间，自动填充
 */
@Data
@TableName("book_category")
public class BookCategory {
    
    /**
     * 主键
     * 
     * 数据库自增主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 分类名称
     * 
     * 图书分类的名称，用于分类展示
     */
    @TableField("name")
    private String name;
    
    /**
     * 分类描述
     * 
     * 图书分类的详细描述信息
     */
    @TableField("description")
    private String description;
    
    /**
     * 创建时间
     * 
     * 记录分类的创建时间，由MyBatis-Plus自动填充
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     * 
     * 记录分类的最后更新时间，由MyBatis-Plus自动填充
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}