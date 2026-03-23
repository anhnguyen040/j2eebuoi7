package com.example.demo.model;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    
    @NotBlank(message = "Username không được để trống")
    private String username;
    
    private String password;
    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "student_role", 
               joinColumns = @JoinColumn(name = "student_id"), 
               inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;
}
