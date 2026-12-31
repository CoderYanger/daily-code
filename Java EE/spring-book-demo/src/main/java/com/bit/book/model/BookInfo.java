package com.bit.book.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class BookInfo {
    private Integer id;
//    private Integer bookId;//图书ID
    private String bookName;//书名
    private String author;//作者
    private Integer count;//数量
    private BigDecimal price;//价格，不要使用double、float，会丢精度
    private String publish;//出版社
    private Integer status;//状态:0-删除,1-正常,2-不允许借阅，有状态就不设置delete_flag了
    private String statusCN;//中文状态说明
    private Date createTime;//创建时间
    private Date updateTime;//更新时间
}
