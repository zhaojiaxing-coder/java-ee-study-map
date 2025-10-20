package com.aura.springbook.mapper;

import com.aura.springbook.model.BorrowRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface BorrowRecordMapper extends BaseMapper<BorrowRecord> {
    
    /**
     * 根据用户ID查询借阅记录
     * @param userId 用户ID
     * @return 借阅记录列表
     */
    @Select("SELECT * FROM borrow_record WHERE user_id = #{userId} ORDER BY borrow_time DESC")
    List<BorrowRecord> selectByUserId(@Param("userId") Long userId);
    
    /**
     * 更新图书库存（增加）
     * @param bookId 图书ID
     * @return 更新记录数
     */
    @Update("UPDATE book SET stock = stock + 1 WHERE id = #{bookId}")
    int increaseBookStock(@Param("bookId") Long bookId);
    
    /**
     * 更新图书库存（减少）
     * @param bookId 图书ID
     * @return 更新记录数
     */
    @Update("UPDATE book SET stock = stock - 1 WHERE id = #{bookId} AND stock > 0")
    int decreaseBookStock(@Param("bookId") Long bookId);
}