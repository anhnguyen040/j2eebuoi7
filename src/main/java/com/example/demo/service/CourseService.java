package com.example.demo.service;

import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    // Sửa lại đường dẫn này để ảnh hiện ngay lập tức và không bị mất khi restart
    private final String UPLOAD_DIR = "uploads/";

    // Lấy tất cả (Dùng cho Admin Dashboard)
    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    // Câu 1: Lấy danh sách phân trang (5 học phần/trang)
    public Page<Course> getCoursesPaged(int page) {
        return courseRepository.findAll(PageRequest.of(page, 5));
    }

    // Câu 8: Tìm kiếm theo tên
    public List<Course> searchCourses(String keyword) {
        return courseRepository.findByNameContainingIgnoreCase(keyword);
    }

    // Câu 2: Lưu Course kèm upload ảnh
    public void saveCourse(Course course, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            // Tạo thư mục nếu chưa có
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            
            // Copy file vào thư mục uploads
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            // Lưu tên file vào Database
            course.setImage(fileName);
        }
        courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public Course getById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }
}