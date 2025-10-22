package com.aura.springbook.model.vo;

import com.aura.springbook.model.Book;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 图书 VO类  便于前端展示
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BookVO extends Book {
    /**
     * 图书所属分类的名称，用于前端展示
     */
    private String categoryName;
}