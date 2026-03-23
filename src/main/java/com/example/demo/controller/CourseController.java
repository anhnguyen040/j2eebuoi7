package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class CourseController {
    @Autowired private CourseService courseService;

    @GetMapping({"/", "/course-lis"})
    public String home(Model model, 
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(required = false) String keyword) {
        
        // Câu 8: Xử lý tìm kiếm
        if (keyword != null && !keyword.isEmpty()) {
            List<Course> searchResults = courseService.searchCourses(keyword);
            model.addAttribute("courses", searchResults);
            model.addAttribute("totalPages", 0); // Ẩn phân trang khi search
        } else {
            // Câu 1: Xử lý phân trang (5 item/trang)
            Page<Course> coursePage = courseService.getCoursesPaged(page);
            model.addAttribute("courses", coursePage.getContent());
            model.addAttribute("totalPages", coursePage.getTotalPages());
            model.addAttribute("currentPage", page);
        }
        return "home";
    }
}