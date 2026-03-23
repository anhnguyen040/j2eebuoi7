package com.example.demo.controller;

import com.example.demo.model.Enrollment;
import com.example.demo.model.Student;
import com.example.demo.model.Course;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
public class EnrollmentController {
    
    @Autowired 
    private EnrollmentRepository enrollmentRepository;
    
    @Autowired 
    private StudentRepository studentRepository;
    
    @Autowired 
    private CourseService courseService;

    // Câu 6: Xử lý Đăng ký học phần (Chỉ dành cho STUDENT)
    // Đường dẫn: /enroll/1, /enroll/2...
    @GetMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        // Tìm thông tin Student dựa trên username đang đăng nhập
        Student student = studentRepository.findByUsername(userDetails.getUsername());
        Course course = courseService.getById(courseId);

        if (student != null && course != null) {
            // Kiểm tra nếu đã đăng ký rồi thì không lưu trùng (Option)
            // if (enrollmentRepository.findByStudentAndCourse(student, course) == null) { ... }

            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);
            enrollment.setEnrollDate(new Date()); // Lưu ngày giờ hiện tại
            
            enrollmentRepository.save(enrollment);
        }
        
        // Sau khi đăng ký xong, chuyển hướng về trang danh sách khóa học của tôi
        return "redirect:/my-courses";
    }

    // Câu 7: Hiển thị trang danh sách khóa học đã đăng ký
    // Đường dẫn: /my-courses
    @GetMapping("/my-courses")
    public String myCourses(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        Student student = studentRepository.findByUsername(userDetails.getUsername());
        
        if (student != null) {
            List<Enrollment> myEnrollments = enrollmentRepository.findByStudent(student);
            model.addAttribute("enrollments", myEnrollments);
        }
        
        // Trả về file templates/my-courses.html
        return "my-courses";
    }
}