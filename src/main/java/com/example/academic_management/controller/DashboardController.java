package com.example.academic_management.controller;



import com.example.academic_management.model.Student;
import com.example.academic_management.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    private final StudentRepository repo;

    public DashboardController(StudentRepository repo) { this.repo = repo; }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        var students = repo.findAll();

        // Gender pie
        Map<String, Long> genderCounts = students.stream()
                .collect(Collectors.groupingBy(Student::getGender, Collectors.counting()));

        // Year-wise gender bar
        Map<String, Map<String, Long>> yearGender = students.stream()
                .collect(Collectors.groupingBy(Student::getYear,
                        Collectors.groupingBy(Student::getGender, Collectors.counting())));

        model.addAttribute("genderCounts", genderCounts);
        model.addAttribute("yearGender", yearGender);
        return "dashboard";
    }
}
