package example.mybaits_demo2.mapper;

import example.mybaits_demo2.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * @ClassName UserInfoXmlMapper
 * @Description xml方式 学习使用 mybatis
 * @Author ZJX
 * @Date 2024/8/16 20:28
 * @Version 1.0
 */

@Mapper
public interface UserInfoXmlMapper {
    Integer insert(UserInfo userInfo);

    Integer delete(Integer id);

    Integer update(UserInfo userInfo);
}
