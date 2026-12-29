package com.bite.spring.demo;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

public class JsonTest {
    @Test
    void testObjectToJson() {
        ObjectMapper objectMapper = new ObjectMapper();
        //创建Java对象
        UserInfo userInfo = new UserInfo("CoderYanger",21,1);
        //对象转json
        String s = objectMapper.writeValueAsString(userInfo);
        System.out.println(s);
    }

    @Test
    void testJsonToObject() {
        ObjectMapper objectMapper = new ObjectMapper();
        //定义一个json字符串
        String s="{\"age\":21,\"gender\":1,\"name\":\"CoderYanger\"}";
        //json转对象
        UserInfo userInfo=objectMapper.readValue(s,UserInfo.class);
        System.out.println(userInfo);
    }
}
