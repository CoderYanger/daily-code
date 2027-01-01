package com.bit.book.model;

import com.bit.book.enums.ResultCodeEnum;
import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-20
 * Time: 21:59
 */
@Data
public class Result<T> {
    private ResultCodeEnum code;//-1 未登录 200 正常响应 -2 出错
    private String errMsg;
//    private Object data;//具体数据,这个Object可以是对象、String
    //由于类型都不同，所以可以使用泛型
    private T data;
    //成功
    public static <T> Result success(T data){
        Result result = new Result();
        result.setCode(ResultCodeEnum.SUCCESS);
        result.setErrMsg("");
        result.setData(data);
        //这时候直接返回result就行
        return result;
    }

    //失败
    public static <T> Result fail(String errMsg){
        Result result = new Result();
        result.setCode(ResultCodeEnum.FAIL);
        result.setErrMsg(errMsg);
        //如果你觉得失败也要有信息，那么就可以加上data，不然就是null就可以了
//        result.setData(data);
        //这时候直接返回result就行
        return result;
    }

    //未登录
    public static <T> Result unlogin(){
        Result result = new Result();
        result.setCode(ResultCodeEnum.UNLOGIN);
        result.setErrMsg("用户未登录");
        //如果你觉得失败也要有信息，那么就可以加上data，不然就是null就可以了
//        result.setData(null);//这个就可以不写了，不写就是null
        //这时候直接返回result就行
        return result;
    }
}
