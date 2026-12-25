package com.bite.spring.demo.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
//@Getter
//@Setter
public class MessageInfo {
    private Integer id;
    private  String from;//谁写的
    private  String to;//写给谁的
    private  String message;//内容是啥
    private Integer deleteFlag;
    private Date createTime;
    private Date updateTime;
}
