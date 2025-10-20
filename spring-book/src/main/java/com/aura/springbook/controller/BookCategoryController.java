package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class BookCategoryController {
    
    @Autowired
    private BookCategoryService bookCategoryService;
    
    /**
     * 查询所有分类
     */
    @GetMapping
    public R<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = bookCategoryService.getAllCategories();
        return ResponseUtil.success(categories);
    }
    
    /**
     * 查询单个分类
     */
    @GetMapping("/{id}")
    public R<BookCategory> getCategoryById(@PathVariable Long id) {
        BookCategory category = bookCategoryService.getCategoryById(id);
        if (category != null) {
            return ResponseUtil.success(category);
        } else {
            return ResponseUtil.notFound();
        }
    }
}