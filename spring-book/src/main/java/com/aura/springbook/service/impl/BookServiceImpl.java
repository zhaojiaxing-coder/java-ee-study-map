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

/**
 * 图书服务实现类
 * 
 * 继承MyBatis-Plus的ServiceImpl，实现BookService接口
 * 提供图书相关的业务逻辑实现
 */
@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {
    
    @Autowired
    private BookMapper bookMapper;
    
    /**
     * 分页查询所有图书
     * 
     * 使用MyBatis-Plus的分页功能查询所有图书
     * 
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    @Override
    public IPage<Book> getBooksByPage(int current, int size) {
        Page<Book> page = new Page<>(current, size);
        return bookMapper.selectPage(page, null);
    }
    
    /**
     * 根据分类ID分页查询图书
     * 
     * 使用QueryWrapper构建查询条件，按分类ID查询图书
     * 
     * @param categoryId 分类ID
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    @Override
    public IPage<Book> getBooksByCategory(Long categoryId, int current, int size) {
        Page<Book> page = new Page<>(current, size);
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category_id", categoryId);
        return bookMapper.selectPage(page, queryWrapper);
    }
    
    /**
     * 根据关键词搜索图书
     * 
     * 使用QueryWrapper构建模糊查询条件，搜索图书标题或作者
     * 
     * @param keyword 关键词
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    @Override
    public IPage<Book> searchBooks(String keyword, int current, int size) {
        Page<Book> page = new Page<>(current, size);
        QueryWrapper<Book> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("title", keyword).or().like("author", keyword);
        return bookMapper.selectPage(page, queryWrapper);
    }
    
    /**
     * 根据ID获取图书详情
     * 
     * 直接调用Mapper根据ID查询图书记录
     * 
     * @param id 图书ID
     * @return 图书详情
     */
    @Override
    public Book getBookDetail(Long id) {
        return bookMapper.selectById(id);
    }
}