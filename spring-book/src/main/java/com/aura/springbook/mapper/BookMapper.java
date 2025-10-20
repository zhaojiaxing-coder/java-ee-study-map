package com.aura.springbook.mapper;

import com.aura.springbook.model.Book;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface BookMapper extends BaseMapper<Book> {
    
    /**
     * 根据分类ID查询图书列表
     * @param categoryId 分类ID
     * @return 图书列表
     */
    @Select("SELECT * FROM book WHERE category_id = #{categoryId}")
    List<Book> selectByCategoryId(@Param("categoryId") Long categoryId);
    
    /**
     * 根据关键词搜索图书（标题或作者）
     * @param keyword 关键词
     * @return 图书列表
     */
    @Select("SELECT * FROM book WHERE title LIKE CONCAT('%', #{keyword}, '%') OR author LIKE CONCAT('%', #{keyword}, '%')")
    List<Book> selectByKeyword(@Param("keyword") String keyword);
}