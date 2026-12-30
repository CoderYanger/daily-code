package com.bit.book.controller;

import com.bit.book.constant.Constants;
import com.bit.book.enums.BookStatusEnum;
import com.bit.book.enums.ResultCodeEnum;
import com.bit.book.model.*;
import com.bit.book.service.BookService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Book;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-10-25
 * Time: 13:43
 */
@Slf4j//添加日志
@RequestMapping("/book")
@RestController
public class BookController {
    @Autowired
    private BookService bookService;//此时还未初始化，还是none

    //之前不用的老接口就不用了，可以删掉了
//    @RequestMapping("/getList")
//    public List<BookInfo> getList(){
//        //此时这个代码就可以不要了
////        BookService bookService=new BookService();
//        return bookService.getList();
//    }

    @RequestMapping(value = "/addBook",produces = "application/json")
    public String addBook(BookInfo bookInfo){
        log.info("添加图书,request:",bookInfo);
        //1.参数校验
        //此处校验非常粗糙，因为没有校验长度太长是否合法
        if(!StringUtils.hasLength(bookInfo.getBookName())
            ||!StringUtils.hasLength(bookInfo.getAuthor())
            ||bookInfo.getCount()==null
            ||bookInfo.getPrice()==null
            ||!StringUtils.hasLength(bookInfo.getPublish())
            ||bookInfo.getStatus()==null
        ){
            log.error("添加图书,参数不合法,request:{}",bookInfo);
            //图书名不能为空,作者不能为空,数量不能为空,价格不能为空,出版社不能为空,状态不能为空
            return "参数不合法";
        }
        //2.存储数据
        //3.返回结果
        try{
            bookService.addBook(bookInfo);
            return "";//返回空字符串表示成功
        }catch (Exception e){
            log.error("添加图书异常,e:{}",e);//打印堆栈日志的话，{}可以省略
            return "添加图书发生异常";
        }
    }
    //图书列表
    @RequestMapping("/getListByPage")
    public Result<ResponseResult<BookInfo>> getListByPage(PageRequest pageRequest, HttpSession session){
//        //参数校验
//        //返回数据
//
//        //空指针判断
//        if(session.getAttribute(Constants.SESSION_USER_KEY)==null){
//            //也是返回用户未登录的情况
//            return Result.unlogin();
//        }
////        HttpSession session = request.getSession(true);//从Cookie中获取SessionId,然后根据SessionId获取到Session对象
////// true:没有拿到Session会帮我们创建一个Seesion对象,false:没拿到也不创建Session对象
//        //也可以这么写👇
//        UserInfo userInfo = (UserInfo)session.getAttribute(Constants.SESSION_USER_KEY);
//        if(userInfo==null||userInfo.getId()<=0){
//            //用户未登录
//            return Result.unlogin();//这时候也是用一行即可
////            Result result = new Result();
////            result.setCode(ResultCodeEnum.UNLOGIN);
////            result.setErrMsg("用户未登录");
////            result.setData(null);
////            //这时候直接返回result就行
////            return result;
//            //单单返回空对象表示含义模糊:前端不知道是后端出错了、根本没数据、用户未登录哪一个
////            return new ResponseResult<>();
//        }
        ResponseResult<BookInfo> listByPage = bookService.getListByPage(pageRequest);
//        //把上面未登录的6行代码复制过来改改就行
//        Result result = new Result();
//        result.setCode(ResultCodeEnum.SUCCESS);
//        result.setErrMsg("");
//        result.setData(listByPage);
//        //这时候直接返回result就行
//        return result;
//        return listByPage;

//        Result result = new Result<>();
//        result.success(listByPage);
        return Result.success(listByPage);//一行即可返回了
    }

    //查询
    @RequestMapping("/queryBookById")
    public BookInfo queryBookById(Integer bookId){
        //打个日志
        log.info("查询图书信息,bookId:"+bookId);
        return bookService.queryBookById(bookId);
    }

    //更新
    @RequestMapping(value = "/updateBook")
    public Result updateBook(BookInfo bookInfo){
        //打个日志
        log.info("修改图书,bookInfo:{}"+bookInfo);//对象使用{}括起来
        //更新只能返回Integer,但是我们现在需要的是String,就不能直接返回Service了
        try {
            bookService.updateBook(bookInfo);
            //成功
            return Result.success("");
        }catch (Exception e){
            log.error("修改图书发生异常,e:",e);//不是给前端返回的,是咱们自己看的
            return Result.fail("修改图书发生异常");
        }
    }

    //删除
    @RequestMapping(value = "/deleteBook")
    public Result deleteBook(Integer bookId){
        //打个日志
        log.info("删除图书,bookId:{}"+bookId);//对象使用{}括起来
        //更新只能返回Integer,但是我们现在需要的是String,就不能直接返回Service了
        try {
            //还是需要对象就再封装一个
            BookInfo bookInfo=new BookInfo();
            bookInfo.setId(bookId);//设置Id
            bookInfo.setStatus(BookStatusEnum.DELETED.getCode());//设置状态
            bookService.updateBook(bookInfo);
            //成功
            return Result.success("");
        }catch (Exception e){
            log.error("删除图书发生异常,e:",e);//不是给前端返回的,是咱们自己看的
            return Result.fail("删除图书发生异常");
        }
    }

    //我们可以还使用String,为了教大家举一反三,这次使用Boolean类型来写
    @RequestMapping("/batchDelete")
    //传一个集合,可以是数组也可以是List,对于前端都是一样的
    //但是对于后端不同,要是使用List要加个注解,使用数组就不用加
    public Boolean batchDelete(@RequestParam List<Integer> ids){
        log.info("批量删除图书,ids:{}",ids);
        try {
            bookService.batchDelete(ids);
            return true;
        }catch(Exception e){
            log.error("批量删除图书失败,e:",e);
            return false;
        }
    }
}
