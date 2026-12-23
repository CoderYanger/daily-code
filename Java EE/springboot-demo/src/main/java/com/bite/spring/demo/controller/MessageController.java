package com.bite.spring.demo.controller;

import com.bite.spring.demo.model.MessageInfo;
import com.bite.spring.demo.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-10-24
 * Time: 16:13
 */
@RequestMapping("/message")
@RestController
public class MessageController {
    @Autowired
    private MessageService messageService;
    //之前是直接从 List 中拿的，现在就不要了，我们的数据已经不存储在这里了
//    private List<MessageInfo> messageInfoList=new ArrayList<>();

    @PostMapping(value = "/publish")
//    @PostMapping(value = "/publish",produces = "application/json")
    public String publish(@RequestBody MessageInfo messageInfo){
        //@RequestBody是从请求正文中拿数据，而JSON的请求数据就在请求正文中
        //@ResponseBody是响应正文的数据
        //先判断是否为空
        if(!StringUtils.hasLength(messageInfo.getFrom())
                ||!StringUtils.hasLength(messageInfo.getTo())
                ||!StringUtils.hasLength(messageInfo.getMessage())){
            return "{\"ok\":0}";//上面加上produces = "application/json"以转成JSON
        }
        //把传的请求放进来
        //存储留言
        messageService.addMessage(messageInfo);
//        messageInfoList.add(messageInfo);
        return "{\"ok\":1}";
    }

    @GetMapping("/getList")
    public List<MessageInfo> getList(){
//        return messageInfoList;
        //从数据库里拿
        return messageService.queryAll();
    }
}
