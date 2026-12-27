package com.bite.spring.demo.service;

import com.bite.spring.demo.mapper.MessageMapper;
import com.bite.spring.demo.model.MessageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-17
 * Time: 17:12
 */
@Service
public class MessageService {
    @Autowired//Service调用Mapper，所以把Mapper注入进来
    private MessageMapper messageMapper;
    public void addMessage(MessageInfo messageInfo) {
        messageMapper.insertMessage(messageInfo);
    }

    public List<MessageInfo> queryAll() {
        return messageMapper.queryAll();
    }
}
