package example.mybatisplus_demo.model;

import lombok.Data;

import java.util.Date;

/**
 * @ClassName Userinfo
 * @Description 学习 mybatis
 * @Author ZJX
 * @Date 2024/8/26 15:50
 * @Version 1.0
 */

@Data
public class Userinfo {
    private Integer id;
    private String username;
    private String password;
    private Integer age;
    private Integer gender;
    private String phone;
    private Integer deleteFlag;
    private Date createTime;
    private Date updateTime;
}
