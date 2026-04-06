package com.example.userservice.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@Entity
@Table(name = "users")
@Data
public class UserJPA implements User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
