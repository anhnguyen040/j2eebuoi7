package com.example.demo.controller;

import com.example.demo.model.Role;
import com.example.demo.model.Student;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.HashSet;
import java.util.Set;

@Controller
public class AuthController {
    @Autowired private StudentRepository studentRepository;
    @Autowired private RoleRepository roleRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute Student student) {
        // Mã hóa mật khẩu
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        
        // Gán quyền STUDENT mặc định (Câu 3)
        Role userRole = roleRepository.findByName("STUDENT");
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        student.setRoles(roles);
        
        studentRepository.save(student);
        return "redirect:/login?success";
    }
}