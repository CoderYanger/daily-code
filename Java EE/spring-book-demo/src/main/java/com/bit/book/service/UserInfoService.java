package com.bit.book.service;

import com.bit.book.mapper.UserInfoMapper;
import com.bit.book.model.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-17
 * Time: 21:43
 */
@Service
public class UserInfoService {
    @Autowired
    private UserInfoMapper userInfoMapper;
    public UserInfo queryUserInfoByName(String name) {
        return userInfoMapper.queryUserInfoByName(name);
    }
}
