package com.aura.springbook.model.vo;

import com.aura.springbook.common.enums.BorrowStatusEnum;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 借阅记录VO类
 */
@Data
public class BorrowRecordVO {
    /**
     * 主键
     */
    private Long id;
    
    /**
     * 图书标题
     */
    private String bookTitle;
    
    /**
     * 借阅时间
     */
    private LocalDateTime borrowTime;
    
    /**
     * 状态（0-未归还，1-已归还）
     */
    private Integer status;
    
    /**
     * 归还时间（null表示未归还）
     */
    private LocalDateTime returnTime;
    
    /**
     * 获取状态描述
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