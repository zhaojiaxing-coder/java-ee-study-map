package com.aura.springbook.service;

import com.aura.springbook.model.Book;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.model.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface AdminService {
    
    /**
     * 创建图书分类
     * @param category 图书分类信息
     * @return 是否创建成功
     */
    boolean createCategory(BookCategory category);
    
    /**
     * 更新图书分类
     * @param category 图书分类信息
     * @return 是否更新成功
     */
    boolean updateCategory(BookCategory category);
    
    /**
     * 删除图书分类
     * @param categoryId 分类ID
     * @return 是否删除成功
     */
    boolean deleteCategory(Long categoryId);
    
    /**
     * 获取所有图书分类
     * @return 图书分类列表
     */
    List<BookCategory> getAllCategories();
    
    /**
     * 创建图书
     * @param book 图书信息
     * @return 是否创建成功
     */
    boolean createBook(Book book);
    
    /**
     * 更新图书
     * @param book 图书信息
     * @return 是否更新成功
     */
    boolean updateBook(Book book);
    
    /**
     * 删除图书
     * @param bookId 图书ID
     * @return 是否删除成功
     */
    boolean deleteBook(Long bookId);
    
    /**
     * 更新图书库存
     * @param bookId 图书ID
     * @param stock 库存数量
     * @return 是否更新成功
     */
    boolean updateBookStock(Long bookId, int stock);
    
    /**
     * 获取所有用户
     * @return 用户列表
     */
    List<User> getAllUsers();
    
    /**
     * 更新用户角色
     * @param userId 用户ID
     * @param role 角色
     * @return 是否更新成功
     */
    boolean updateUserRole(Long userId, String role);
}