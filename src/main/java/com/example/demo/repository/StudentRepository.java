package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Tìm kiếm sinh viên theo username để phục vụ Spring Security đăng nhập (Câu 5)
    // Và để kiểm tra khi đăng ký tài khoản (Câu 3)
    Student findByUsername(String username);
    
    // Bạn cũng có thể thêm tìm kiếm theo email nếu cần mở rộng tính năng
    Student findByEmail(String email);
}