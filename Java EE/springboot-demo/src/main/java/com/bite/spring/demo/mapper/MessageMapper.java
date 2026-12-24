package com.bite.spring.demo.mapper;

import com.bite.spring.demo.model.MessageInfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-17
 * Time: 16:50
 */
@Mapper
public interface MessageMapper {
    //这个案例我们用注解的方式来写
    /**
     * 查询所有留言信息
     */
    @Select("select * from message_info where delete_flag=0")
    List<MessageInfo> queryAll();
    /**
     * 发表留言
     */
    @Insert("insert into message_info (`from`, `to`, message) values (#{from},#{to},#{message})")
    Integer insertMessage(MessageInfo messageInfo);
}
