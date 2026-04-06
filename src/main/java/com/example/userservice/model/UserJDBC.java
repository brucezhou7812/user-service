package com.example.userservice.model;

import lombok.Data;

@Data
public class UserJDBC implements User {
    private Long id;
    private String name;
}
