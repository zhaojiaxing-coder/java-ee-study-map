package example.mybatisplus_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import example.mybatisplus_demo.model.Userinfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * @ClassName UserInfoMapper
 * @Description 学习 mybatis
 * @Author ZJX
 * @Date 2024/8/26 15:54
 * @Version 1.0
 */
@Mapper
public interface UserInfoMapper extends BaseMapper<Userinfo> {

}
