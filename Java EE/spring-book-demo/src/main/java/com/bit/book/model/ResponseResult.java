package com.bit.book.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-18
 * Time: 21:04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseResult<T> {//使用泛型以适应更多类型
    private Integer total;//所有记录数
    private List<T> records;//当前页数据
    //我在响应的时候把结果给前端带过去
    private PageRequest pageRequest;

//    private int code;
//    private String errMsg;//错误信息
}
