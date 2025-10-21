package com.aura.springbook.service.impl;

import com.aura.springbook.mapper.BookCategoryMapper;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.service.BookCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 图书分类服务实现类
 * 
 * 继承MyBatis-Plus的ServiceImpl，实现BookCategoryService接口
 * 提供图书分类相关的业务逻辑实现
 */
@Service
public class BookCategoryServiceImpl extends ServiceImpl<BookCategoryMapper, BookCategory> implements BookCategoryService {
    
    @Autowired
    private BookCategoryMapper bookCategoryMapper;
    
    /**
     * 获取所有图书分类
     * 
     * 直接调用Mapper查询所有分类记录
     * 
     * @return 图书分类列表
     */
    @Override
    public List<BookCategory> getAllCategories() {
        return bookCategoryMapper.selectList(null);
    }
    
    /**
     * 根据ID获取图书分类
     * 
     * 直接调用Mapper根据ID查询分类记录
     * 
     * @param id 分类ID
     * @return 图书分类信息
     */
    @Override
    public BookCategory getCategoryById(Long id) {
        return bookCategoryMapper.selectById(id);
    }
}