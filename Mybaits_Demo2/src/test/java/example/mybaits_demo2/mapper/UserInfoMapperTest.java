package example.mybaits_demo2.mapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class UserInfoMapperTest {

    //    单元测试代码 用于测试mapper
    @Autowired
    private UserInfoMapper userInfoMapper; // 注入的对象`
    @Test
    void select() {
        System.out.println(userInfoMapper.select());
    }
}