package com.bit.book.model;

import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-18
 * Time: 21:11
 */
//封装成对象
@Data
public class PageRequest {
    private Integer currentPage=1;
    private Integer pageSize=10;
    //把offset计算的逻辑放在这里，放在Service也行
    private Integer offset;

    public Integer getOffset() {
        return (currentPage-1)*pageSize;
    }
}
