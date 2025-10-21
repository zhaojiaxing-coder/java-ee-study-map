package com.aura.springbook.mapper;

import com.aura.springbook.model.BorrowRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 借阅记录Mapper接口
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供基本的CRUD操作
 * 同时定义了一些自定义的查询和更新方法
 * <p>
 * 提供以下功能：
 * 1. 基本的增删改查操作（继承自BaseMapper）
 * 2. 根据用户ID查询借阅记录
 * 3. 更新图书库存（增加/减少）
 */
public interface BorrowRecordMapper extends BaseMapper<BorrowRecord> {

    /**
     * 根据用户ID查询借阅记录
     * <p>
     * 查询指定用户的所有借阅记录，按借阅时间倒序排列
     *
     * @param userId 用户ID
     * @return 借阅记录列表
     */
    @Select("SELECT * FROM borrow_record WHERE user_id = #{userId} ORDER BY borrow_time DESC")
    List<BorrowRecord> selectByUserId(@Param("userId") Long userId);

    /**
     * 更新图书库存（增加）
     * <p>
     * 归还图书时增加图书库存
     *
     * @param bookId 图书ID
     * @return 更新记录数
     */
    @Update("UPDATE book SET stock = stock + 1 WHERE id = #{bookId}")
    int increaseBookStock(@Param("bookId") Long bookId);

    /**
     * 更新图书库存（减少）
     * <p>
     * 借阅图书时减少图书库存
     *
     * @param bookId 图书ID
     * @return 更新记录数
     */
    @Update("UPDATE book SET stock = stock - 1 WHERE id = #{bookId} AND stock > 0")
    int decreaseBookStock(@Param("bookId") Long bookId);
}