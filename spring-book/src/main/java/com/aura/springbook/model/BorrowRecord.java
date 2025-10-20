package com.aura.springbook.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 借阅记录实体类
 * 对应数据库表：borrow_record
 */
@Data
@TableName("borrow_record")
public class BorrowRecord {
    
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 借阅人ID
     */
    @TableField("user_id")
    private Long userId;
    
    /**
     * 图书ID
     */
    @TableField("book_id")
    private Long bookId;
    
    /**
     * 借阅时间
     */
    @TableField("borrow_time")
    private LocalDateTime borrowTime;
    
    /**
     * 归还时间（null表示未归还）
     */
    @TableField("return_time")
    private LocalDateTime returnTime;
    
    /**
     * 状态（0-未归还，1-已归还）
     */
    @TableField("status")
    private Integer status;
    
    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}