package com.aura.springbook.service.impl;

import com.aura.springbook.mapper.BookCategoryMapper;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.service.BookCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookCategoryServiceImpl extends ServiceImpl<BookCategoryMapper, BookCategory> implements BookCategoryService {
    
    @Autowired
    private BookCategoryMapper bookCategoryMapper;
    
    @Override
    public List<BookCategory> getAllCategories() {
        return bookCategoryMapper.selectList(null);
    }
    
    @Override
    public BookCategory getCategoryById(Long id) {
        return bookCategoryMapper.selectById(id);
    }
}