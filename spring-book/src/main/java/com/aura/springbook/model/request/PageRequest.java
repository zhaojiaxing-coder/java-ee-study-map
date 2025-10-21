package com.aura.springbook.model.request;

import lombok.Data;

/**
 * 分页请求类
 * 
 * 用于接收分页查询的请求参数
 * 
 * 字段说明：
 * - current: 当前页号
 * - pageSize: 页面大小
 * - sortField: 排序字段
 * - sortOrder: 排序顺序
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     * 
     * 请求的当前页码，默认为第1页
     */
    private int current = 1;

    /**
     * 页面大小
     * 
     * 每页显示的记录数，默认为10条
     */
    private int pageSize = 10;

    /**
     * 排序字段
     * 
     * 用于排序的字段名
     */
    private String sortField;

    /**
     * 排序顺序（默认降序）
     * 
     * 排序顺序，ascend表示升序，descend表示降序
     */
    private String sortOrder = "descend";
}