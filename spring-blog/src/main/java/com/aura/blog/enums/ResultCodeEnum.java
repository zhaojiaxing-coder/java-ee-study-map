package com.aura.blog.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应结果码枚举类
 * 定义系统中使用的响应状态码
 * 
 * @AllArgsConstructor: Lombok注解，为所有字段生成一个全参数构造函数
 * @Getter: Lombok注解，为所有字段生成getter方法
 */
@AllArgsConstructor
public enum ResultCodeEnum {
    /** 业务处理成功 */
    SUCCESS(200),
    
    /** 后端出错 */
    ERROR(-2),
    
    /** 未登录 */
    UNLOGIN(-1);

    /** 状态码 */
    @Getter
    private final int code;

}
