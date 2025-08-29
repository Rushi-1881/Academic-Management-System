package com.example.academic_management.controller;

import com.example.academic_management.model.Student;
import com.example.academic_management.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hod")
public class HodController {

    private final StudentRepository repo;

    public HodController(StudentRepository repo) {
        this.repo = repo;
    }

    // GET all students
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", repo.findAll());
        model.addAttribute("student", new Student());
        return "hod-students"; // Template: hod-students.html
    }

    // POST add student
    @PostMapping("/students")
    public String addStudent(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/hod/students";
    }

    // POST delete student
    @PostMapping("/students/{id}/delete")
    public String deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/hod/students";
    }

    @Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }
}

}
