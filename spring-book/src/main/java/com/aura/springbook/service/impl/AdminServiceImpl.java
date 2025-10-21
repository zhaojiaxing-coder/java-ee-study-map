package com.aura.springbook.service.impl;

import com.aura.springbook.mapper.BookCategoryMapper;
import com.aura.springbook.mapper.BookMapper;
import com.aura.springbook.mapper.UserMapper;
import com.aura.springbook.model.Book;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.model.User;
import com.aura.springbook.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 管理员服务实现类
 * 
 * 实现管理员相关的业务操作，包括：
 * 1. 图书分类管理（增删改查）
 * 2. 图书信息管理（增删改查、库存调整）
 * 3. 用户管理（查询用户、角色调整）
 * 
 * 所有方法都通过控制器的权限检查后调用
 */
@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private BookCategoryMapper bookCategoryMapper;
    
    @Autowired
    private BookMapper bookMapper;
    
    @Autowired
    private UserMapper userMapper;
    
    /**
     * 创建图书分类
     * 
     * 直接调用Mapper插入新的分类记录
     * 
     * @param category 图书分类信息
     * @return 是否创建成功
     */
    @Override
    public boolean createCategory(BookCategory category) {
        return bookCategoryMapper.insert(category) > 0;
    }
    
    /**
     * 更新图书分类
     * 
     * 直接调用Mapper更新分类记录
     * 
     * @param category 图书分类信息
     * @return 是否更新成功
     */
    @Override
    public boolean updateCategory(BookCategory category) {
        return bookCategoryMapper.updateById(category) > 0;
    }
    
    /**
     * 删除图书分类
     * 
     * 删除前检查是否有图书属于这个分类，如果有则不能删除
     * 使用@Transactional注解保证数据一致性
     * 
     * @param categoryId 分类ID
     * @return 是否删除成功
     */
    @Override
    @Transactional
    public boolean deleteCategory(Long categoryId) {
        // 先检查是否有图书属于这个分类
        int bookCount = bookMapper.selectCountByCategoryId(categoryId);
        if (bookCount > 0) {
            // 如果有图书属于这个分类，不能删除
            return false;
        }
        return bookCategoryMapper.deleteById(categoryId) > 0;
    }
    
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
     * 创建图书
     * 
     * 直接调用Mapper插入新的图书记录
     * 
     * @param book 图书信息
     * @return 是否创建成功
     */
    @Override
    public boolean createBook(Book book) {
        return bookMapper.insert(book) > 0;
    }
    
    /**
     * 更新图书
     * 
     * 直接调用Mapper更新图书记录
     * 
     * @param book 图书信息
     * @return 是否更新成功
     */
    @Override
    public boolean updateBook(Book book) {
        return bookMapper.updateById(book) > 0;
    }
    
    /**
     * 删除图书
     * 
     * 删除前检查是否有未归还的借阅记录，如果有则不能删除
     * 
     * @param bookId 图书ID
     * @return 是否删除成功
     */
    @Override
    public boolean deleteBook(Long bookId) {
        // 检查是否有未归还的借阅记录
        int borrowCount = bookMapper.selectUnreturnedCountByBookId(bookId);
        if (borrowCount > 0) {
            // 如果有未归还的借阅记录，不能删除
            return false;
        }
        return bookMapper.deleteById(bookId) > 0;
    }
    
    /**
     * 更新图书库存
     * 
     * 先查询图书信息，然后更新库存字段
     * 
     * @param bookId 图书ID
     * @param stock 库存数量（不能为负数）
     * @return 是否更新成功
     */
    @Override
    public boolean updateBookStock(Long bookId, int stock) {
        Book book = bookMapper.selectById(bookId);
        if (book != null) {
            book.setStock(stock);
            return bookMapper.updateById(book) > 0;
        }
        return false;
    }
    
    /**
     * 获取所有用户
     * 
     * 直接调用Mapper查询所有用户记录
     * 
     * @return 用户列表
     */
    @Override
    public List<User> getAllUsers() {
        return userMapper.selectList(null);
    }
    
    /**
     * 更新用户角色
     * 
     * 先查询用户信息，然后更新角色字段
     * 
     * @param userId 用户ID
     * @param role 角色（USER/ADMIN）
     * @return 是否更新成功
     */
    @Override
    public boolean updateUserRole(Long userId, String role) {
        User user = userMapper.selectById(userId);
        if (user != null) {
            user.setRole(role);
            return userMapper.updateById(user) > 0;
        }
        return false;
    }
}