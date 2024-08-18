package example.mybaits_demo2.model;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @ClassName UserInfo
 * @Description UserInfo 对象
 * @Author ZJX
 * @Date 2024/8/14 22:21
 * @Version 1.0
 */

@Data
public class UserInfo {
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
