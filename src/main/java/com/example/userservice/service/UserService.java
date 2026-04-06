package com.example.userservice.service;

import com.example.userservice.model.User;
import com.example.userservice.model.UserJDBC;
import java.util.List;

public interface UserService {
    void createUser(String name);
    void BatchCreateUsers(List<String> names);
    void deleteUserById(Long id);
    void updateUserNameById(Long id, String name);
    User findUserById(Long id);
    List<User> findAllUsers();
    List<User> findAllUsersWithPagination(int page, int size);
    List<User> findAllUsersWithPaginationViaCursor(int page, int size);
}
