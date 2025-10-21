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

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private BookCategoryMapper bookCategoryMapper;
    
    @Autowired
    private BookMapper bookMapper;
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public boolean createCategory(BookCategory category) {
        return bookCategoryMapper.insert(category) > 0;
    }
    
    @Override
    public boolean updateCategory(BookCategory category) {
        return bookCategoryMapper.updateById(category) > 0;
    }
    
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
    
    @Override
    public List<BookCategory> getAllCategories() {
        return bookCategoryMapper.selectList(null);
    }
    
    @Override
    public boolean createBook(Book book) {
        return bookMapper.insert(book) > 0;
    }
    
    @Override
    public boolean updateBook(Book book) {
        return bookMapper.updateById(book) > 0;
    }
    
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
    
    @Override
    public boolean updateBookStock(Long bookId, int stock) {
        Book book = bookMapper.selectById(bookId);
        if (book != null) {
            book.setStock(stock);
            return bookMapper.updateById(book) > 0;
        }
        return false;
    }
    
    @Override
    public List<User> getAllUsers() {
        return userMapper.selectList(null);
    }
    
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