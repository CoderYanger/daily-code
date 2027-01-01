package com.bit.book.service;

//import com.bit.book.dao.BookDao;
import com.bit.book.enums.BookStatusEnum;
import com.bit.book.mapper.BookMapper;
import com.bit.book.model.BookInfo;
import com.bit.book.model.PageRequest;
import com.bit.book.model.ResponseResult;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-10-25
 * Time: 18:27
 */
//@Component
@Service
public class BookService {
//    @Autowired
//    private BookDao bookDao;

    @Autowired
    private BookMapper bookMapper;

    //这个也不用了，可以删掉了
//    public List<BookInfo> getList(){
////        BookDao bookDao=new BookDao();//此时这里就可以不要了
//        //理应从数据库中查询图书信息，但是还未学习数据库相关操作，暂且mock数据
//        //mock:造假数据，用于自行测试
//        List<BookInfo> bookInfos=bookDao.mockData();
//        //注意，实际开发中可借阅这个东西应该交给前端做(有时候领导觉得需要改个名字啥的后端不好处理)
//        //对结果进行二次处理
//        for(BookInfo bookInfo:bookInfos){
//            if(bookInfo.getStatus()==1){
//                bookInfo.setStatusCN("可借阅");
//            }else{
//                bookInfo.setStatusCN("不可借阅");
//            }
//        }
//        return bookInfos;
//    }

    //添加图书
    public void addBook(BookInfo bookInfo){
        bookMapper.addBook(bookInfo);
    }

    public ResponseResult<BookInfo> getListByPage(PageRequest pageRequest){
        //1.获得总图书数
        //2.获取当前页的数据
        Integer count=bookMapper.count();
        List<BookInfo> bookInfos=bookMapper.selectBooksByPage(pageRequest);
        //对结果进行二次处理
        for(BookInfo bookInfo:bookInfos){
            //用下面这一行代替原本的if-else,用getDesc()拿到枚举结果
            bookInfo.setStatusCN(BookStatusEnum.getStatusByCode(bookInfo.getStatus()).getDesc());
//            if(bookInfo.getStatus()==1){
//                bookInfo.setStatusCN("可借阅");
//            }else{
//                bookInfo.setStatusCN("不可借阅");
//            }
        }
        ResponseResult<BookInfo> bookInfoResponseResult=new ResponseResult<>();
        //加上@AllArgsConstructor之后就可以返回有参的了,下面三行就可以删掉了
//        bookInfoResponseResult.setTotal(count);
//        bookInfoResponseResult.setRecods(bookInfos);
//        return bookInfoResponseResult;
        return new ResponseResult<>(count,bookInfos,pageRequest);
    }

    //与业务相关的都放在Service,Mapper只做一些简单的增删改查,如果想对数据组合整合聚合什么的,就放在Service里做
    public BookInfo queryBookById(Integer bookId) {
        return bookMapper.queryBookId(bookId);
    }

    public void updateBook(BookInfo bookInfo) {
        bookMapper.updateBook(bookInfo);
    }

    public Integer batchDelete(List<Integer> ids){
        return bookMapper.batchDelete(ids);
    }
}