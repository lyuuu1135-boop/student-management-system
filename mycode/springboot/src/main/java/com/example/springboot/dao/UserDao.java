package com.example.springboot.dao;

import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface UserDao extends Mapper<User> {

    List<User> selectAll();

    //    根据用户名查询，查询跟参数相同的用户名 返回一个用户
    @Select("select * from user where `userName` = #{userName}")
    User findByUsername(@Param("userName") String userName);

//    @Insert("INSERT INTO user (userName, password) VALUES (#{userName}, #{password})")
//    void insertSelective(
//            @Param("userName") String userName,
//            @Param("password") String password
//    );
}