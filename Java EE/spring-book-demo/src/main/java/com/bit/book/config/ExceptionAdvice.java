package com.bit.book.config;

import com.bit.book.model.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.spi.DirStateFactory;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-24
 * Time: 17:08
 */
@Slf4j
@ControllerAdvice
@ResponseBody
//@RestControllerAdvice
public class ExceptionAdvice {
//    @ExceptionHandler
//    public Result handler(Exception e){
//        //打个日志
//        log.error("发生异常,e:",e);
//        //发生异常的时候就可以捕获了
//        return Result.fail("内部错误，请联系管理员");
//    }
//
//    @ExceptionHandler
//    public Result handler(NullPointerException e){
//        //打个日志
//        log.error("发生异常,e:",e);
//        //发生异常的时候就可以捕获了
//        return Result.fail("发生空指针异常，请联系管理员");
//    }
//
//    @ExceptionHandler
//    public Result handler(IndexOutOfBoundsException e){
//        //打个日志
//        log.error("发生异常,e:",e);
//        //发生异常的时候就可以捕获了
//        return Result.fail("数组越界异常，请联系管理员");
//    }

    //在注释里可以写上声明异常的类型
    @ExceptionHandler(Exception.class)
    public Result handler(Exception e){
        //打个日志
        log.error("发生异常,e:",e);
        //发生异常的时候就可以捕获了
        return Result.fail("内部错误，请联系管理员");
    }

    @ExceptionHandler(NullPointerException.class)
    public Result handler2(Exception e){
        //打个日志
        log.error("发生异常,e:",e);
        //发生异常的时候就可以捕获了
        return Result.fail("发生空指针异常，请联系管理员");
    }

    @ExceptionHandler(IndexOutOfBoundsException.class)
    public Result handler3(Exception e){
        //打个日志
        log.error("发生异常,e:",e);
        //发生异常的时候就可以捕获了
        return Result.fail("数组越界异常，请联系管理员");
    }
}
