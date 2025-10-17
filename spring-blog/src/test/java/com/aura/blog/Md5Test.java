package com.aura.blog;

import org.junit.jupiter.api.Test;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class Md5Test {
    @Test
    void test(){
        String password = "123456";
        String s = DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
        System.out.println(s);

        String salt = UUID.randomUUID().toString().replace("-","");
        System.out.println(salt);
    }

    @Test
    void enrypt(){
        String password = "123456";

        String salt = UUID.randomUUID().toString().replace("-","");
        //md5(盐值+明文)
        String secretPassword = DigestUtils.md5DigestAsHex((salt+password).getBytes(StandardCharsets.UTF_8));

        //数据存储的是:  盐值+密文
        String sqlPassword = salt+secretPassword;
        System.out.println(sqlPassword);
    }

    @Test
    void verify(){
        //用户输入的明文
        String password = "123457";

        String sqlPassword = "fbf78ef9ed6a4357a897081367c99470cde45faae13ee61cf77aadd8717111dd";
        String salt = sqlPassword.substring(0,32);

        String secretPassword= DigestUtils.md5DigestAsHex((salt+password).getBytes(StandardCharsets.UTF_8));

        System.out.println(sqlPassword.equals(salt+secretPassword));


    }
}
