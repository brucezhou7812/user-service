package com.example.userservice.model;

import lombok.Data;

@Data
public class UserMyBatis implements User{
    private Long id;
    private String name;
}
