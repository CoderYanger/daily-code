package com.bit.book.mapper;

import com.bit.book.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-17
 * Time: 21:29
 */
@Mapper
public interface UserInfoMapper {
    @Select("select * from user_info where user_name = #{name}")
    UserInfo queryUserInfoByName(String name);
}
