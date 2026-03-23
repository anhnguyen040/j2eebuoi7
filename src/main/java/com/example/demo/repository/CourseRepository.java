package com.example.demo.repository;

import com.example.demo.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    // Spring Data JPA sẽ tự động triển khai hàm này dựa trên tên hàm
    Page<Course> findAll(Pageable pageable);

    // Tìm kiếm khóa học theo tên (không phân biệt hoa thường)
    List<Course> findByNameContainingIgnoreCase(String keyword);
}