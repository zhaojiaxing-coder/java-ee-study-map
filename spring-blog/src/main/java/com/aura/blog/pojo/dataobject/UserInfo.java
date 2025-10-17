package com.aura.blog.pojo.dataobject;

import lombok.Data;

import java.util.Date;

@Data
public class UserInfo {
    private Integer id;
    private String userName;
    private String password;
    private String githubUrl;
    private String deleteFlag;
    private Date createTime;
    private Date updateTime;

}
