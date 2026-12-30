package com.bit.book.controller;

import com.bit.book.constant.Constants;
import com.bit.book.model.UserInfo;
import com.bit.book.service.UserInfoService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-10-25
 * Time: 13:39
 */
@Slf4j
@RequestMapping("/user")
@RestController
public class UserController {
    //这次就要注入service了
    @Autowired
    private UserInfoService userInfoService;

    /**
     *
     * @param name
     * @param password
     * @param session
     * @return true:密码正确,flase:密码错误
     */
    @RequestMapping("/login")
    public Boolean login(String name, String password, HttpSession session){
        log.info("用户登录,name:"+name);
        //1.参数校验
        //2.校验账号和密码是否正确
        //3.设置session
        //4.返回结果
        if(!StringUtils.hasLength(name)||!StringUtils.hasLength(password)){
            return false;
        }
        //因为还未学习数据相关操作，暂且写死
//        if("admin".equals(name)&&"admin".equals(password)){
//            session.setAttribute("userName",name);
//            return true;
//        }
        //1.根据用户名，获取用户信息
        UserInfo userInfo = userInfoService.queryUserInfoByName(name);
        if(userInfo==null){//查询出来的数据为null
            return false;//直接返回
        }
        if(password.equals(userInfo.getPassword())){//判断用户输入的密码和我数据库查询到的密码是否一样
            userInfo.setPassword("");
            session.setAttribute(Constants.SESSION_USER_KEY,userInfo);//设置Session,咋设置都行，这里就直接把整个对象塞进去了
            return true;
        }
        return false;
    }
}
