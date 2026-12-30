package com.bit.book.config;

import com.bit.book.model.Result;
import lombok.SneakyThrows;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import tools.jackson.databind.ObjectMapper;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-24
 * Time: 10:36
 */
@ControllerAdvice//交给Spring处理,内部也是基于Component实现的
public class ResponseAdvice implements ResponseBodyAdvice {
    @Autowired
    private ObjectMapper objectMapper;
    @Override//是否处理
    public boolean supports(MethodParameter returnType, Class converterType) {
        //false:不处理 true:处理
        return true;
    }

    @SneakyThrows//针对于整个方法加一个try-catch,解决异常
    @Override//写入正文前应该处理点什么
    public @Nullable Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        if(body instanceof String){//如果是String类型,转成JSON返回
            return objectMapper.writeValueAsString(Result.success(body));
        }
        //如果返回结果本身就是Result类型,就不封装处理了
        if(body instanceof Result){
            return body;
        }
        //是其他类型,就进行封装
        return Result.success(body);
    }
}
