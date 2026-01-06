package com.cems.security;

import com.cems.model.Admin;
import com.cems.model.Student;
import com.cems.model.Examiner;
import com.cems.repository.AdminRepository;
import com.cems.repository.StudentRepository;
import com.cems.repository.ExaminerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private ExaminerRepository examinerRepository;
    
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Try student first
        Student student = studentRepository.findByMatricNumber(username).orElse(null);
        if (student != null) {
            return UserPrincipal.create(student);
        }
        
        // Try admin
        Admin admin = adminRepository.findByUsername(username).orElse(null);
        if (admin != null) {
            return UserPrincipal.create(admin);
        }
        
        // Try examiner
        Examiner examiner = examinerRepository.findByEmail(username).orElse(null);
        if (examiner != null) {
            return UserPrincipal.create(examiner);
        }
        
        throw new UsernameNotFoundException("User not found: " + username);
    }
    
    @Transactional
    public UserDetails loadUserById(Long id, String userType) {
        switch (userType.toUpperCase()) {
            case "STUDENT":
                Student student = studentRepository.findById(id)
                        .orElseThrow(() -> new UsernameNotFoundException("Student not found: " + id));
                return UserPrincipal.create(student);
            case "ADMIN":
                Admin admin = adminRepository.findById(id)
                        .orElseThrow(() -> new UsernameNotFoundException("Admin not found: " + id));
                return UserPrincipal.create(admin);
            case "EXAMINER":
                Examiner examiner = examinerRepository.findById(id)
                        .orElseThrow(() -> new UsernameNotFoundException("Examiner not found: " + id));
                return UserPrincipal.create(examiner);
            default:
                throw new UsernameNotFoundException("Unknown user type: " + userType);
        }
    }
}
