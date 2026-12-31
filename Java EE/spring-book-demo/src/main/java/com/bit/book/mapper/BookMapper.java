package com.bit.book.mapper;

import com.bit.book.model.BookInfo;
import com.bit.book.model.PageRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-18
 * Time: 16:01
 */
@Mapper
public interface BookMapper {
    @Insert("insert into book_info (book_name,author,count,price,publish,`status`) " +
            "values (#{bookName},#{author},#{count},#{price},#{publish},#{status})")
    Integer addBook(BookInfo bookInfo);

    //返回第pageNum页的图书列表
    @Select("select * from book_info where `status` != 0 limit #{offset},#{pageSize}")
    List<BookInfo> selectBooksByPage(PageRequest pageRequest);

    //返回总图书数
    @Select("select count(1) from book_info where `status` != 0")
    Integer count();

    //查询
    @Select("select * from book_info where `status` != 0 and id = #{bookId}")
    BookInfo queryBookId(Integer bookId);

    //更新:有些需要改，有些不需要改，所以需要动态SQL进行拼接，但是用注解写太麻烦了，所以使用XML方式实现
    Integer updateBook(BookInfo bookInfo);

    Integer batchDelete(List<Integer> ids);
}
