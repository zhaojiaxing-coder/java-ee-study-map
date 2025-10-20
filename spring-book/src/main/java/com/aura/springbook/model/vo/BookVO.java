package com.aura.springbook.model.vo;

import com.aura.springbook.model.Book;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BookVO extends Book {
    /**
     * 分类名称
     */
    private String categoryName;
}