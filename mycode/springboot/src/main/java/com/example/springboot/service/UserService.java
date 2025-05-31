package com.example.springboot.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.springboot.common.ResultCode;
import com.example.springboot.dao.UserDao;
import com.example.springboot.entity.User;
import com.example.springboot.exception.CustomException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Resource
    private UserDao userDao;

    public List<User> GetAll(){

        return userDao.selectAll();
    }

    public User userRegister(User user) {
        // 插入数据库前做一下用户名唯一性校验，
        String userName = user.getUserName();
//        String password = user.getPassword();
        // 先拿到用户输入的用户名
        User dbUser = userDao.findByUsername(userName);
        if (ObjectUtil.isNotEmpty(dbUser)){
            throw new CustomException(ResultCode.USER_EXIST_ERROR);
        }
        userDao.insertSelective(user);
        return user;
    }
}