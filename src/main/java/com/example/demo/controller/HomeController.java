package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Collections;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    // Đảm bảo ĐÂY LÀ NƠI DUY NHẤT có GetMapping("/home")
    @GetMapping("/home")
    public String home(
            @RequestParam(defaultValue = "0") int page, 
            Model model) {
        
        try {
            Page<Course> coursePage = courseService.getCoursesPaged(page);

            if (coursePage != null) {
                model.addAttribute("courses", coursePage.getContent());
                model.addAttribute("currentPage", page);
                model.addAttribute("totalPages", coursePage.getTotalPages());
            } else {
                model.addAttribute("courses", Collections.emptyList());
                model.addAttribute("currentPage", 0);
                model.addAttribute("totalPages", 0);
            }
        } catch (Exception e) {
            System.err.println("Lỗi trùng lặp hoặc xử lý tại HomeController: " + e.getMessage());
            model.addAttribute("courses", Collections.emptyList());
            model.addAttribute("totalPages", 0);
        }

        return "home";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }
}