package com.example.demo.service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Lấy tất cả danh mục để hiển thị trong thẻ <select> ở Form Course
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Tìm danh mục theo ID
    public Category getById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    // Thêm hoặc cập nhật danh mục
    public void save(Category category) {
        categoryRepository.save(category);
    }

    // Xóa danh mục
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}