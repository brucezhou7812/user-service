package com.example.userservice.service.impl;

import com.example.userservice.dao.UserDao;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserDao userDao;
    public UserServiceImpl(UserDao userDao){
        this.userDao = userDao;
    }
    @Override
    public void createUser(String name) {
        userDao.insertUser(name);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void BatchCreateUsers(List<String> names) {
       userDao.batchInsertUsers(names);
    }

    @Override
    public void deleteUserById(Long id) {
        userDao.deleteUserById(id);
    }

    @Override
    public void updateUserNameById(Long id, String name) {
        userDao.updateUserNameById(id,name);
    }

    @Override
    public User findUserById(Long id) {
        return userDao.findUserById(id);
    }

    @Override
    public List<User> findAllUsers() {
        return userDao.findAllUsers();
    }

    @Override
    public List<User> findAllUsersWithPagination(int page, int size) {
        return userDao.findAllUsers();
    }

    @Override
    public List<User> findAllUsersWithPaginationViaCursor(int page, int size) {
        return userDao.findAllUsersByPageCursor(page,size);
    }
}
