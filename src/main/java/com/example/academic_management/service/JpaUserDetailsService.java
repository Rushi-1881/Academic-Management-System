package com.example.academic_management.service;



import com.example.academic_management.repository.TeacherRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.stereotype.Service;

@Service
public class JpaUserDetailsService implements UserDetailsService {
    private final TeacherRepository repo;

    public JpaUserDetailsService(TeacherRepository repo) { this.repo = repo; }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var t = repo.findByTeacherId(username)
                .orElseThrow(() -> new UsernameNotFoundException("Teacher not found: " + username));
        UserBuilder u = User.withUsername(t.getTeacherId())
                .password(t.getPassword())
                .roles(t.getRole().replace("ROLE_", ""));
        return u.build();
    }
}

