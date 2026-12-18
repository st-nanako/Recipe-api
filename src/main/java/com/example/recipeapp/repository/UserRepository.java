package com.example.recipeapp.repository;

import com.example.recipeapp.dto.User;
import com.example.recipeapp.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final UserMapper userMapper;

    public UserRepository(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User selectUserByName(String username){
        return userMapper.selectUserByName(username);
    }

    public void insertUser(String username,String password){
        userMapper.insertUser(username,password);
    }

}
