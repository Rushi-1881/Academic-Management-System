package com.example.academic_management;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.academic_management.model.Teacher;
import com.example.academic_management.repository.TeacherRepository;

@SpringBootApplication
public class AcademicManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AcademicManagementApplication.class, args);
	}

	 @Bean
    CommandLineRunner seed(TeacherRepository teachers, PasswordEncoder encoder) {
        return args -> {
            if (teachers.count() == 0) {
                Teacher t = new Teacher();
                t.setTeacherId("T1001");           // Username
                t.setName("HOD");
                t.setPassword(encoder.encode("password")); // Password
                t.setRole("ROLE_TEACHER");
                teachers.save(t);
            }
        };
	}
}

	
	
	

