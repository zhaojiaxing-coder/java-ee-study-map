package com.aura.springbook.common.util;

import com.aura.springbook.common.constant.BookConstants;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 分页工具类
 * <p>
 * 提供分页相关的通用方法，包括：
 * 1. 分页参数验证和默认值处理
 * 2. 分页对象转换
 * 3. 空分页对象创建
 * <p>
 * 使用BookConstants中的常量来限制分页参数的合理范围
 */
public class PageUtil {

    /**
     * 转换分页对象
     * <p>
     * 将一种类型的分页对象转换为另一种类型的分页对象
     * 通常用于将数据库实体转换为VO对象
     *
     * @param sourcePage 源分页对象
     * @param converter  转换函数
     * @param <T>        源类型
     * @param <R>        目标类型
     * @return 转换后的分页对象
     */
    public static <T, R> IPage<R> convert(IPage<T> sourcePage, Function<T, R> converter) {
        IPage<R> targetPage = new Page<>(sourcePage.getCurrent(), sourcePage.getSize(), sourcePage.getTotal());
        List<R> targetRecords = sourcePage.getRecords().stream()
                .map(converter)
                .collect(Collectors.toList());
        targetPage.setRecords(targetRecords);
        targetPage.setPages(sourcePage.getPages());
        return targetPage;
    }

    /**
     * 验证分页参数
     * <p>
     * 检查页码和每页大小是否在合理范围内
     * 页码必须大于0，每页大小必须大于0且不超过最大限制
     *
     * @param page 页码
     * @param size 每页大小
     * @return 是否有效
     */
    public static boolean validatePageParams(int page, int size) {
        return page > 0 && size > 0 && size <= BookConstants.MAX_PAGE_SIZE; // 使用常量限制每页最大记录数
    }

    /**
     * 获取默认页码
     * <p>
     * 如果页码无效则返回默认页码
     *
     * @param page 页码
     * @return 有效页码
     */
    public static int getDefaultPage(int page) {
        return page > 0 ? page : BookConstants.DEFAULT_PAGE;
    }

    /**
     * 获取默认每页大小
     * <p>
     * 如果每页大小无效则返回默认值，且不超过最大限制
     *
     * @param size 每页大小
     * @return 有效每页大小
     */
    public static int getDefaultSize(int size) {
        return size > 0 && size <= BookConstants.MAX_PAGE_SIZE ? size : BookConstants.DEFAULT_PAGE_SIZE;
    }

    /**
     * 创建空的分页对象
     * <p>
     * 当查询结果为空时，返回一个空的分页对象
     *
     * @param page 页码
     * @param size 每页大小
     * @param <T>  数据类型
     * @return 空的分页对象
     */
    public static <T> IPage<T> emptyPage(int page, int size) {
        return new Page<>(page, size, 0);
    }
}