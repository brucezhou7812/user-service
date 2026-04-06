package com.example.userservice.service.impl;

import com.example.userservice.dao.UserMapper;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceMyBatis implements UserService {
    private final UserMapper userMapper;
    public UserServiceMyBatis(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    @Override
    public void createUser(String name) {
        this.userMapper.insertUser(name);
    }

    @Override
    public void BatchCreateUsers(List<String> names) {
        this.userMapper.batchInsertUsers(names);
    }

    @Override
    public void deleteUserById(Long id) {
        this.userMapper.deleteUser(id);
    }

    @Override
    public void updateUserNameById(Long id, String name) {
        this.userMapper.updateUser(id, name);
    }

    @Override
    public User findUserById(Long id) {
        return this.userMapper.getUserById(id);
    }

    @Override
    public List<User> findAllUsers() {
        return this.userMapper.getAllUsers();
    }

    @Override
    public List<User> findAllUsersWithPagination(int page, int size) {
        return this.userMapper.getUsersWithPagination((page) * size, size);
    }

    @Override
    public List<User> findAllUsersWithPaginationViaCursor(int page, int size) {
        return this.userMapper.getUsersWithPaginationWithCursor((long) (page) * size, size);
    }
}
