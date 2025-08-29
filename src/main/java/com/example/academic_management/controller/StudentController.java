package com.example.academic_management.controller;

import com.example.academic_management.model.Student;
import com.example.academic_management.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;
    public StudentController(StudentRepository repo) { this.repo = repo; }

    // List + Add form
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", repo.findAll());
        model.addAttribute("student", new Student());
        return "students";
    }

    // Add
    @PostMapping
    public String add(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/students";
    }

    // Delete
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/students";
    }

    // Search by ID
    @GetMapping("/search")
    public String search(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            var s = repo.findById(id).orElse(null);
            model.addAttribute("students", s == null ? java.util.List.of() : java.util.List.of(s));
        } else {
            model.addAttribute("students", repo.findAll());
        }
        model.addAttribute("student", new Student());
        return "students";
    }

    // Edit page
    @GetMapping("/{id}/edit")
    public String editPage(@PathVariable Long id, Model model) {
        var s = repo.findById(id).orElseThrow();
        model.addAttribute("student", s);
        return "student-edit";
    }

    // Update (POST for simplicity)
    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Student form) {
        var s = repo.findById(id).orElseThrow();
        s.setName(form.getName());
        s.setGender(form.getGender());
        s.setYear(form.getYear());
        s.setAttendance(form.getAttendance());
        s.setMarks(form.getMarks());
        s.setAddress(form.getAddress());
        s.setPhone(form.getPhone());
        repo.save(s);
        return "redirect:/students";
    }
}
