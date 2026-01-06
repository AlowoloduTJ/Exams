package com.cems.controller;

import com.cems.dto.ExamDTO;
import com.cems.model.Question;
import com.cems.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {
    
    @Autowired
    private ExamService examService;
    
    @GetMapping
    public ResponseEntity<Page<ExamDTO>> getAllExams(Pageable pageable) {
        return ResponseEntity.ok(examService.getAllExams(pageable));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ExamDTO> getExamById(@PathVariable Long id) {
        return ResponseEntity.ok(examService.getExamById(id));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamDTO> createExam(@RequestBody ExamDTO dto) {
        return ResponseEntity.ok(examService.createExam(dto));
    }
    
    @GetMapping("/{id}/questions")
    public ResponseEntity<List<Question>> getExamQuestions(@PathVariable Long id,
                                                           @RequestParam(defaultValue = "50") int count) {
        return ResponseEntity.ok(examService.getRandomizedQuestions(id, count));
    }
}
