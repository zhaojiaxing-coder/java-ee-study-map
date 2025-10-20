package com.aura.springbook.service.impl;

import com.aura.springbook.mapper.BookMapper;
import com.aura.springbook.model.Book;
import com.aura.springbook.service.BookService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {
    
    @Autowired
    private BookMapper bookMapper;
    
    @Override
    public IPage<Book> getBooksByPage(int current, int size) {
        Page<Book> page = new Page<>(current, size);
        return bookMapper.selectPage(page, null);
    }
    
    @Override
    public IPage<Book> getBooksByCategory(Long categoryId, int current, int size) {
        Page<Book> page = new Page<>(current, size);
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category_id", categoryId);
        return bookMapper.selectPage(page, queryWrapper);
    }
    
    @Override
    public IPage<Book> searchBooks(String keyword, int current, int size) {
        Page<Book> page = new Page<>(current, size);
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("title", keyword).or().like("author", keyword);
        return bookMapper.selectPage(page, queryWrapper);
    }
    
    @Override
    public Book getBookDetail(Long id) {
        return bookMapper.selectById(id);
    }
}