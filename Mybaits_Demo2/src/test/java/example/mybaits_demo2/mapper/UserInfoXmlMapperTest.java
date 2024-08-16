package example.mybaits_demo2.mapper;

import example.mybaits_demo2.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserInfoXmlMapperTest {

    @Autowired
    private UserInfoXmlMapper userInfoXmlMapper;
    @Test
    void insert() {
        UserInfo userInfo = new UserInfo();
        userInfo.setAge(16);
        userInfo.setPassword("1232322");
        userInfo.setUsername("接口1");
        userInfo.setGender(1);
        userInfo.setPhone("11111111");
        userInfoXmlMapper.insert(userInfo);
    }
}