package com.aura.springbook.model.vo;

import com.aura.springbook.model.Book;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 图书VO类
 * 
 * 用于图书详情展示的视图对象，继承自Book实体类
 * 添加了分类名称字段，便于前端展示
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BookVO extends Book {
    /**
     * 分类名称
     * 
     * 图书所属分类的名称，用于前端展示
     */
    private String categoryName;
}