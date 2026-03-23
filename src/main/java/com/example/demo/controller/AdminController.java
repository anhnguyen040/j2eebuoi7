package com.example.demo.controller;

import com.example.demo.service.CourseService;
import com.example.demo.service.CategoryService; // Đã thêm
import com.example.demo.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("courseCount", courseService.getAll().size());
        // Bạn có thể thêm thống kê category nếu muốn
        return "admin/dashboard";
    }

    @GetMapping("/courses")
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAll());
        return "admin/course-list";
    }

    // --- SỬA LỖI UNREACHABLE CODE Ở ĐÂY ---
    @GetMapping("/courses/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        // Chuyển dòng này lên trước return
        model.addAttribute("categories", categoryService.getAllCategories()); 
        return "admin/course-form";
    }

    @PostMapping("/courses/save")
    public String save(@ModelAttribute Course course, 
                       @RequestParam("imageFile") MultipartFile imageFile) throws IOException {
        courseService.saveCourse(course, imageFile);
        return "redirect:/admin/courses";
    }

    // --- SỬA LỖI UNREACHABLE CODE Ở ĐÂY ---
    @GetMapping("/courses/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        // Chuyển dòng này lên trước return
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/course-form";
    }

    @GetMapping("/courses/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }
}