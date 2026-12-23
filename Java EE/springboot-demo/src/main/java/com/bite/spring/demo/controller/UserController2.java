package com.bite.spring.demo.controller;

import com.bite.spring.demo.model.MessageInfo;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/user")
@RestController
public class UserController2 {
    //既支持get，又支持post
    @RequestMapping("/m1")
    public String m1(){
        return "m1";
    }
    //只支持get
    @RequestMapping(value = "/m2",method = RequestMethod.GET)
    public String m2(){
        return "m2";
    }
    //只支持post
    @RequestMapping(value = "/m3",method = RequestMethod.POST)
    public String m3(){
        return "m3";
    }
    //参数可以跟多个
    @RequestMapping(value = "/m6",method = {RequestMethod.GET,RequestMethod.POST})
    public String m6(){
        return "m6";
    }
    //只支持get
    @GetMapping("/m4")
    public String m4(){
        return "m4";
    }
    //只支持post
    @PostMapping("/m5")
    public String m5(){
        return "m5";
    }

    public void testLombok(){
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setFrom("");
    }
}
