package com.cems.controller;

import com.cems.dto.ResultDTO;
import com.cems.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/results")
public class ResultController {
    
    @Autowired
    private ResultService resultService;
    
    @GetMapping("/student/{studentId}")
    public ResponseEntity<Page<ResultDTO>> getStudentResults(@PathVariable Long studentId,
                                                            Pageable pageable) {
        return ResponseEntity.ok(resultService.getStudentResults(studentId, pageable));
    }
    
    @GetMapping("/exam/{examId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<ResultDTO>> getExamResults(@PathVariable Long examId,
                                                          Pageable pageable) {
        return ResponseEntity.ok(resultService.getExamResults(examId, pageable));
    }
    
    @PostMapping("/calculate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResultDTO> calculateResult(@RequestParam Long studentId,
                                                     @RequestParam Long examId,
                                                     @RequestParam(required = false) Integer objectiveScore,
                                                     @RequestParam(required = false) Double essayScore) {
        return ResponseEntity.ok(resultService.calculateAndSaveResult(
                studentId, examId, objectiveScore, essayScore));
    }
}
