package com.example.academic_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String name;
    @NotBlank private String gender;
    @NotBlank private String year;

    @Min(0) @Max(100)
    private Integer attendance;

    @Min(0) @Max(100)
    private Integer marks;

    private String address;
    private String phone;

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getYear() { return year; }
    public Integer getAttendance() { return attendance; }
    public Integer getMarks() { return marks; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setYear(String year) { this.year = year; }
    public void setAttendance(Integer attendance) { this.attendance = attendance; }
    public void setMarks(Integer marks) { this.marks = marks; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
}
