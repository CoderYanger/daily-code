package com.bit.book.enums;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-21
 * Time: 11:26
 */
public enum ResultCodeEnum {
    UNLOGIN(-1),
    SUCCESS(200),
    FAIL(-2);

    private int code;
    ResultCodeEnum(int code){
        this.code=code;
    }
}
