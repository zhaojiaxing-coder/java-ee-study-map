package com.example.springmvc_demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.minidev.json.JSONUtil;

public class JSONTest {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonstr = "{\"iD\":12,\"name\":\"zhanghsan\",\"age\":5}";
//        json字符串转对象
        Student student = objectMapper.readValue(jsonstr,Student.class);
        System.out.println(student);

//        对象转字符串
        String s = objectMapper.writeValueAsString(student);
        System.out.println(s);

    }


}
