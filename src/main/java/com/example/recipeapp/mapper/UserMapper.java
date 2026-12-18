package com.example.recipeapp.mapper;

import com.example.recipeapp.dto.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT id,username,password FROM users WHERE username=#{username}")
    User selectUserByName(String username);

    @Insert("INSERT INTO users(username,password) VALUES (#{username},#{password})")
    void insertUser(String username,String password);
}
