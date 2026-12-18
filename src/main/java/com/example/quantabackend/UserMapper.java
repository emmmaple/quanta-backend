package com.example.quantabackend;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    // 登录时查用户
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    // 注册时插入新用户
    @Insert("INSERT INTO user(username, password) VALUES(#{username}, #{password})")
    int insertUser(String username, String password);
}