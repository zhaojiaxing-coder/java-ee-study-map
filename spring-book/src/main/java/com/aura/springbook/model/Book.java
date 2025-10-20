package com.aura.springbook.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 图书实体类
 * 对应数据库表：book
 */
@Data
@TableName("book")
public class Book {
    
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 图书标题
     */
    @TableField("title")
    private String title;
    
    /**
     * 作者
     */
    @TableField("author")
    private String author;
    
    /**
     * ISBN编号
     */
    @TableField("isbn")
    private String isbn;
    
    /**
     * 所属分类ID
     */
    @TableField("category_id")
    private Long categoryId;
    
    /**
     * 库存数量
     */
    @TableField("stock")
    private Integer stock;
    
    /**
     * 图书简介
     */
    @TableField("description")
    private String description;
    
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
}