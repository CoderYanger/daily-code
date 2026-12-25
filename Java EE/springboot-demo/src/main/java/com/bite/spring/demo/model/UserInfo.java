package com.bite.spring.demo.model;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-10-17
 * Time: 17:42
 */
public class UserInfo {
    private String name;
    private int gender;
    private int age;

    //为方便操作，我们用构造方法构造对象
    //Alt+Insert：快速生成构造方法
    public UserInfo(String name, int gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }
    //Alt+Insert：快速生成 get 和 set 方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGender() {
        return gender;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    //toString默认打印的是内存地址的16进制，所以我们要重写toString方法
    //Alt+Insert：选择Generate快速重写toString方法

    @Override
    public String toString() {
        return "UserInfo{"+
                "name='"+name+'\''+
                ",gender="+gender+
                ",age="+age+
                '}';
    }
}
