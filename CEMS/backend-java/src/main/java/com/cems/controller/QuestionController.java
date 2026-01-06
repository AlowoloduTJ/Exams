package com.cems.controller;

import com.cems.dto.QuestionDTO;
import com.cems.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/questions")
@PreAuthorize("hasRole('ADMIN')")
public class QuestionController {
    
    @Autowired
    private QuestionService questionService;
    
    @GetMapping
    public ResponseEntity<Page<QuestionDTO>> getAllQuestions(Pageable pageable) {
        return ResponseEntity.ok(questionService.getAllQuestions(pageable));
    }
    
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<?> getQuestionsBySubject(@PathVariable Long subjectId) {
        return ResponseEntity.ok(questionService.getQuestionsBySubject(subjectId));
    }
    
    @PostMapping
    public ResponseEntity<QuestionDTO> createQuestion(@RequestBody QuestionDTO dto,
                                                      @RequestParam Long adminId) {
        return ResponseEntity.ok(questionService.createQuestion(dto, adminId));
    }
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadQuestions(@RequestParam("file") MultipartFile file,
                                            @RequestParam Long subjectId,
                                            @RequestParam Long adminId) {
        questionService.uploadQuestionsFromFile(file, subjectId, adminId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Questions uploaded successfully");
        return ResponseEntity.ok(response);
    }
}
