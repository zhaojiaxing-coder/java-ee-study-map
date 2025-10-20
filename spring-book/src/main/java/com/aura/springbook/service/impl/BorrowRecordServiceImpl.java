package com.aura.springbook.service.impl;

import com.aura.springbook.common.constant.BookConstants;
import com.aura.springbook.common.enums.BorrowStatusEnum;
import com.aura.springbook.common.util.BorrowUtil;
import com.aura.springbook.mapper.BookMapper;
import com.aura.springbook.mapper.BorrowRecordMapper;
import com.aura.springbook.model.Book;
import com.aura.springbook.model.BorrowRecord;
import com.aura.springbook.service.BorrowRecordService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BorrowRecordServiceImpl extends ServiceImpl<BorrowRecordMapper, BorrowRecord> implements BorrowRecordService {
    
    @Autowired
    private BorrowRecordMapper borrowRecordMapper;
    
    @Autowired
    private BookMapper bookMapper;
    
    @Override
    @Transactional
    public Long borrowBook(Long userId, Long bookId) {
        // 检查图书库存
        Book book = bookMapper.selectById(bookId);
        if (book == null || book.getStock() <= 0) {
            throw new RuntimeException(BookConstants.ERROR_BOOK_STOCK_EMPTY);
        }
        
        // 创建借阅记录
        BorrowRecord borrowRecord = new BorrowRecord();
        borrowRecord.setUserId(userId);
        borrowRecord.setBookId(bookId);
        borrowRecord.setBorrowTime(LocalDateTime.now()); // 设置借阅时间
        borrowRecord.setStatusEnum(BorrowStatusEnum.NOT_RETURNED); // 0表示未归还
        
        // 保存借阅记录
        borrowRecordMapper.insert(borrowRecord);
        
        // 更新图书库存
        book.setStock(book.getStock() - 1);
        bookMapper.updateById(book);
        
        return borrowRecord.getId();
    }
    
    @Override
    @Transactional
    public boolean returnBook(Long recordId) {
        // 查询借阅记录
        BorrowRecord borrowRecord = borrowRecordMapper.selectById(recordId);
        if (borrowRecord == null || BorrowUtil.isReturned(borrowRecord)) {
            throw new RuntimeException(BookConstants.ERROR_BORROW_RECORD_NOT_FOUND);
        }
        
        // 更新借阅记录状态
        borrowRecord.setStatusEnum(BorrowStatusEnum.RETURNED); // 1表示已归还
        borrowRecord.setReturnTime(LocalDateTime.now()); // 设置归还时间
        borrowRecordMapper.updateById(borrowRecord);
        
        // 更新图书库存
        int result = borrowRecordMapper.increaseBookStock(borrowRecord.getBookId());
        return result > 0;
    }
    
    @Override
    public IPage<BorrowRecord> getBorrowRecordsByUser(Long userId, int current, int size) {
        Page<BorrowRecord> page = new Page<>(current, size);
        QueryWrapper<BorrowRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("borrow_time");
        return borrowRecordMapper.selectPage(page, queryWrapper);
    }
    
    @Override
    public BorrowRecord getBorrowRecordDetail(Long id) {
        return borrowRecordMapper.selectById(id);
    }
}