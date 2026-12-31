package com.bit.book.interceptor;

import com.bit.book.constant.Constants;
import com.bit.book.model.Result;
import com.bit.book.model.UserInfo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.nio.charset.StandardCharsets;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-22
 * Time: 18:15
 */
@Slf4j
@Component//把对象交给Spring创建和管理
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("preHandle目标方法执行前...");
        //true 放行 false 拦截
        //获取session,并设置为false,不存在就不用帮我创建了
        HttpSession session = request.getSession(false);
//        if(session == null||session.getAttribute(Constants.SESSION_USER_KEY)==null){
//            //用户未登录,进行拦截
////            return Result.unlogin();
//            response.setStatus(401);//设置状态码
//            return false;
//        }
//        UserInfo userInfo = (UserInfo)session.getAttribute(Constants.SESSION_USER_KEY);
//        if(userInfo==null||userInfo.getId()<=0){
//            //用户未登录
//            response.setStatus(401);//设置状态码
//            return false;
//        }
        //将上述两个if封装👇
        if(!checkUser(session)){
            //返回信息包含中文需要设置编码
            response.setContentType("text/html;charset=utf-8");
            response.setStatus(401);
            String msg = "用户未登录";
            //给用户打印信息
            response.getOutputStream().write(msg.getBytes("UTF-8"));
            return false;
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        log.info("postHandle目标方法执行后...");
    }

    public boolean checkUser(HttpSession session){
        if(session == null||session.getAttribute(Constants.SESSION_USER_KEY)==null){
            log.warn("用户未登录");
            //用户未登录
            return false;
        }
        UserInfo userInfo = (UserInfo)session.getAttribute(Constants.SESSION_USER_KEY);
        if(userInfo==null||userInfo.getId()<=0){
            log.warn("用户未登录");
            return false;
        }
        log.info("用户已登录");
        return true;
    }

    //咱们也不涉及视图,下面的就不用看了
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
//        log.info("afterCompletion视图渲染完成了...");//就是前端那块内容都弄完了
//    }

}
