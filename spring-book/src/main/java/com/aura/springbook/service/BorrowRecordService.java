package com.aura.springbook.service;

import com.aura.springbook.model.BorrowRecord;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface BorrowRecordService extends IService<BorrowRecord> {
    
    /**
     * 借阅图书
     * @param userId 用户ID
     * @param bookId 图书ID
     * @return 借阅记录ID
     */
    Long borrowBook(Long userId, Long bookId);
    
    /**
     * 归还图书
     * @param recordId 借阅记录ID
     * @return 是否归还成功
     */
    boolean returnBook(Long recordId);
    
    /**
     * 分页查询用户的借阅记录
     * @param userId 用户ID
     * @param current 当前页
     * @param size 每页大小
     * @return 借阅记录分页数据
     */
    IPage<BorrowRecord> getBorrowRecordsByUser(Long userId, int current, int size);
    
    /**
     * 根据ID获取借阅记录详情
     * @param id 借阅记录ID
     * @return 借阅记录详情
     */
    BorrowRecord getBorrowRecordDetail(Long id);
}