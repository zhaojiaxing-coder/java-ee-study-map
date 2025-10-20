package com.aura.springbook.service;

import com.aura.springbook.model.Book;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface BookService extends IService<Book> {
    
    /**
     * 分页查询所有图书
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    IPage<Book> getBooksByPage(int current, int size);
    
    /**
     * 根据分类ID分页查询图书
     * @param categoryId 分类ID
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    IPage<Book> getBooksByCategory(Long categoryId, int current, int size);
    
    /**
     * 根据关键词搜索图书
     * @param keyword 关键词
     * @param current 当前页
     * @param size 每页大小
     * @return 图书分页数据
     */
    IPage<Book> searchBooks(String keyword, int current, int size);
    
    /**
     * 根据ID获取图书详情
     * @param id 图书ID
     * @return 图书详情
     */
    Book getBookDetail(Long id);
}