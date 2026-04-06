package com.example.userservice.controller;

import com.example.userservice.model.User;
import com.example.userservice.model.UserJDBC;
import com.example.userservice.model.UserJPA;
import com.example.userservice.service.UserService;
import com.example.userservice.utils.JsonData;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserServiceController {
    private final UserService userService;
    public UserServiceController(@Qualifier("userServiceJPAImpl") UserService userService){
        this.userService = userService;
    }

    @GetMapping("/getAll")
    public JsonData<List<User>> getAllUsers(){
        return JsonData.buildSuccess(userService.findAllUsers());
    }

    @GetMapping("/getAllWithPagination")
    public JsonData<List<User>> getAllUsersWithPagination(@RequestParam("page") int page, @RequestParam("size") int size){
        return JsonData.buildSuccess(userService.findAllUsersWithPagination(page,size));
    }

    @GetMapping("/getAllWithPaginationViaCursor")
    public JsonData<List<User>> getAllUsersWithPaginationViaCursor(@RequestParam("page") int page, @RequestParam("size") int size){
        return JsonData.buildSuccess(userService.findAllUsersWithPaginationViaCursor(page,size));
    }

    @GetMapping("/getById/{id}")
    public JsonData<User> getUserById(@PathVariable("id") Long id) {
        return JsonData.buildSuccess(userService.findUserById(id));
    }

    @PostMapping("/create")
    public void createUser(@RequestParam("name") String name) {
        userService.createUser(name);
    }

    @PostMapping("/batchCreate")
    public void batchCreateUsers(@RequestBody List<String> names) {
        userService.BatchCreateUsers(names);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUserById(@PathVariable("id") Long id) {
            userService.deleteUserById(id);
    }

    @PostMapping("/update")
    public void updateUserNameById(@RequestBody UserJPA user) {
        userService.updateUserNameById(user.getId(), user.getName());
    }
}
