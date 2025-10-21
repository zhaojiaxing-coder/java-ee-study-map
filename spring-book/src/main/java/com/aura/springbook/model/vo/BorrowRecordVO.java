package com.aura.springbook.model.vo;

import com.aura.springbook.common.enums.BorrowStatusEnum;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 借阅记录VO类
 * 
 * 用于借阅记录列表展示的视图对象
 * 包含了前端展示所需的关键信息
 * 
 * 字段说明：
 * - id: 借阅记录ID
 * - bookTitle: 图书标题
 * - borrowTime: 借阅时间
 * - status: 借阅状态
 * - returnTime: 归还时间
 */
@Data
public class BorrowRecordVO {
    /**
     * 主键
     * 
     * 借阅记录的唯一标识
     */
    private Long id;
    
    /**
     * 图书标题
     * 
     * 借阅图书的标题，便于用户识别
     */
    private String bookTitle;
    
    /**
     * 借阅时间
     * 
     * 图书被借阅的时间
     */
    private LocalDateTime borrowTime;
    
    /**
     * 状态（0-未归还，1-已归还）
     * 
     * 借阅记录的当前状态
     */
    private Integer status;
    
    /**
     * 归还时间（null表示未归还）
     * 
     * 图书被归还的时间，未归还时为null
     */
    private LocalDateTime returnTime;
    
    /**
     * 获取状态描述
     * 
     * 将状态码转换为可读的状态描述
     * 
     * @return 状态描述
     */
    public String getStatusDescription() {
        if (this.status != null) {
            try {
                return BorrowStatusEnum.fromCode(this.status).getDescription();
            } catch (IllegalArgumentException e) {
                return "未知状态";
            }
        }
        return "未知状态";
    }
}