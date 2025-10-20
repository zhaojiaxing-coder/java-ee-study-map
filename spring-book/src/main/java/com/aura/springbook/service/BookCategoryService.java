package com.aura.springbook.service;

import com.aura.springbook.model.BookCategory;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface BookCategoryService extends IService<BookCategory> {
    
    /**
     * 获取所有图书分类
     * @return 图书分类列表
     */
    List<BookCategory> getAllCategories();
    
    /**
     * 根据ID获取图书分类
     * @param id 分类ID
     * @return 图书分类信息
     */
    BookCategory getCategoryById(Long id);
}