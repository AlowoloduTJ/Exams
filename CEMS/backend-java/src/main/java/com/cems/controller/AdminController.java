package com.cems.controller;

import com.cems.dto.ExamDTO;
import com.cems.dto.QuestionDTO;
import com.cems.dto.StudentDTO;
import com.cems.service.ExamService;
import com.cems.service.QuestionService;
import com.cems.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private QuestionService questionService;
    
    @Autowired
    private ExamService examService;
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/dashboard/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        // Add statistics
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/questions")
    public ResponseEntity<Page<QuestionDTO>> getAllQuestions(Pageable pageable) {
        return ResponseEntity.ok(questionService.getAllQuestions(pageable));
    }
    
    @GetMapping("/students")
    public ResponseEntity<Page<StudentDTO>> getAllStudents(Pageable pageable) {
        return ResponseEntity.ok(studentService.getAllStudents(pageable));
    }
    
    @GetMapping("/exams")
    public ResponseEntity<Page<ExamDTO>> getAllExams(Pageable pageable) {
        return ResponseEntity.ok(examService.getAllExams(pageable));
    }
}
