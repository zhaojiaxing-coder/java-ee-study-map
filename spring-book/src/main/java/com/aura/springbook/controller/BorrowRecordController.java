package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.constant.BookConstants;
import com.aura.springbook.common.util.PageUtil;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.model.BorrowRecord;
import com.aura.springbook.model.request.BorrowRequest;
import com.aura.springbook.model.vo.BorrowRecordVO;
import com.aura.springbook.service.BookService;
import com.aura.springbook.service.BorrowRecordService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/borrows")
public class BorrowRecordController {
    
    @Autowired
    private BorrowRecordService borrowRecordService;
    
    @Autowired
    private BookService bookService;
    
    /**
     * 借阅图书（创建记录）
     */
    @PostMapping
    public R<Map<String, Object>> borrowBook(@RequestBody BorrowRequest borrowRequest) {
        try {
            Long recordId = borrowRecordService.borrowBook(borrowRequest.getUserId(), borrowRequest.getBookId());
            Map<String, Object> data = new HashMap<>();
            data.put("id", recordId);
            return ResponseUtil.success(data);
        } catch (Exception e) {
            return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.BOOK_STOCK_EMPTY, e.getMessage());
        }
    }
    
    /**
     * 归还图书（更新记录）
     */
    @PutMapping("/{id}/return")
    public R<String> returnBook(@PathVariable Long id) {
        try {
            boolean result = borrowRecordService.returnBook(id);
            if (result) {
                return ResponseUtil.success(BookConstants.MSG_BOOK_RETURN_SUCCESS);
            } else {
                return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.RETURN_FAIL);
            }
        } catch (Exception e) {
            return ResponseUtil.fail(com.aura.springbook.exception.ResultCode.RETURN_FAIL, e.getMessage());
        }
    }
    
    /**
     * 查询我的借阅记录（分页）
     */
    @GetMapping("/user/{uid}")
    public R<IPage<BorrowRecordVO>> getBorrowRecordsByUser(
            @PathVariable Long uid,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // 验证分页参数
        if (!PageUtil.validatePageParams(page, size)) {
            return ResponseUtil.paramError("分页参数不合法");
        }
        
        page = PageUtil.getDefaultPage(page);
        size = PageUtil.getDefaultSize(size);
        
        IPage<BorrowRecord> records = borrowRecordService.getBorrowRecordsByUser(uid, page, size);
        
        // 转换为VO对象，包含图书标题
        IPage<BorrowRecordVO> voPage = PageUtil.convert(records, record -> {
            BorrowRecordVO vo = new BorrowRecordVO();
            // 只设置需要的字段
            vo.setId(record.getId());
            vo.setBorrowTime(record.getBorrowTime());
            vo.setReturnTime(record.getReturnTime());
            vo.setStatus(record.getStatus());
            
            // 设置图书标题
            com.aura.springbook.model.Book book = bookService.getById(record.getBookId());
            if (book != null) {
                vo.setBookTitle(book.getTitle());
            }
            
            return vo;
        });
        
        return ResponseUtil.success(voPage);
    }
    
    /**
     * 查询单个借阅记录
     */
    @GetMapping("/{id}")
    public R<BorrowRecord> getBorrowRecordDetail(@PathVariable Long id) {
        BorrowRecord record = borrowRecordService.getBorrowRecordDetail(id);
        if (record != null) {
            return ResponseUtil.success(record);
        } else {
            return ResponseUtil.notFound();
        }
    }
}