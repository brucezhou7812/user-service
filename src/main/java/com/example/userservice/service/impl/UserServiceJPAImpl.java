package com.example.userservice.service.impl;

import com.example.userservice.dao.UserDaoJPA;
import com.example.userservice.model.User;
import com.example.userservice.model.UserJPA;
import com.example.userservice.service.UserService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceJPAImpl implements UserService {
    private final UserDaoJPA userDaoJPA;

    public UserServiceJPAImpl(UserDaoJPA userDaoJPA) {
        this.userDaoJPA = userDaoJPA;
     }


    @Override
    public void createUser(String name) {
        UserJPA user = new UserJPA();
        user.setName(name);
        userDaoJPA.save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void BatchCreateUsers(List<String> names) {
        List<UserJPA> users = names.stream().map(name -> {
            UserJPA user = new UserJPA();
            user.setName(name);
            return user;
        }).toList();
        userDaoJPA.saveAll(users);
    }

    @Override
    public void deleteUserById(Long id) {
        userDaoJPA.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUserNameById(Long id, String name) {
        //userDaoJPA.updateUserNameById(id,name);
        UserJPA user = userDaoJPA.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(name);
    }

    @Override
    public User findUserById(Long id) {
        return userDaoJPA.findById(id).get();
    }

    @Override
    public List<User> findAllUsers() {
        return new ArrayList<>(userDaoJPA.findAll());
    }

    @Override
    public List<User> findAllUsersWithPagination(int page, int size) {
        Pageable pageable = Pageable.ofSize(size).withPage(page);
        return new ArrayList<>(userDaoJPA.findAll(pageable).getContent());
    }

    @Override
    public List<User> findAllUsersWithPaginationViaCursor(int page, int size) {
        Pageable pageable = PageRequest.of(0,size);
        return userDaoJPA.findNextPage((long) page*size,pageable);
    }
}
