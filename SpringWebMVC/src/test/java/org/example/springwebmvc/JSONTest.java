package org.example.springwebmvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONTest {
    public static void main(String[] args) throws JsonProcessingException {
        String s = "{\"id\":12,\"name\":\"zhanghsan\",\"age\":5}";

        ObjectMapper objectMapper = new ObjectMapper();

//        json字符串 转成对象
        Student student = objectMapper.readValue(s, Student.class);
        System.out.println(student);

//        对象转字符串
        System.out.println(objectMapper.writeValueAsString(student));

    }
}
