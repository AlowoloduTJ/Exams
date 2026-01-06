package com.cems.service;

import com.cems.dto.ResultDTO;
import com.cems.model.Result;
import com.cems.model.Student;
import com.cems.model.Exam;
import com.cems.repository.ResultRepository;
import com.cems.repository.StudentRepository;
import com.cems.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class ResultService {
    
    @Autowired
    private ResultRepository resultRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private ExamRepository examRepository;
    
    @Autowired
    private EmailService emailService;
    
    public ResultDTO calculateAndSaveResult(Long studentId, Long examId, 
                                           Integer objectiveScore, Double essayScore) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        
        Result result = resultRepository.findByStudentIdAndExamId(studentId, examId)
                .orElse(new Result());
        
        result.setStudent(student);
        result.setExam(exam);
        result.setObjectiveScore(objectiveScore != null ? objectiveScore : 0);
        result.setTotalObjectivePoints(exam.getTotalPoints());
        result.setEssayScore(essayScore != null ? essayScore : 0.0);
        result.setTotalEssayPoints(0); // Set based on exam configuration
        result.setTotalScore((double) objectiveScore + (essayScore != null ? essayScore : 0.0));
        result.setTotalPoints(exam.getTotalPoints());
        result.setPercentage(calculatePercentage(result.getTotalScore(), result.getTotalPoints()));
        result.setGrade(calculateGrade(result.getPercentage()));
        result.setStatus("GRADED");
        result.setGradedAt(LocalDateTime.now());
        result.setSubmittedAt(LocalDateTime.now());
        
        Result saved = resultRepository.save(result);
        
        // Send result distribution emails
        sendResultDistributionEmails(saved);
        
        return convertToDTO(saved);
    }
    
    public Page<ResultDTO> getStudentResults(Long studentId, Pageable pageable) {
        return resultRepository.findByStudentId(studentId, pageable)
                .map(this::convertToDTO);
    }
    
    public Page<ResultDTO> getExamResults(Long examId, Pageable pageable) {
        return resultRepository.findByExamId(examId, pageable)
                .map(this::convertToDTO);
    }
    
    private double calculatePercentage(Double score, Integer total) {
        if (total == 0) return 0.0;
        return (score / total) * 100.0;
    }
    
    private String calculateGrade(double percentage) {
        if (percentage >= 70) return "A";
        if (percentage >= 60) return "B";
        if (percentage >= 50) return "C";
        if (percentage >= 40) return "D";
        return "F";
    }
    
    private void sendResultDistributionEmails(Result result) {
        String studentName = result.getStudent().getFullName();
        String examName = result.getExam().getExamName();
        String resultDetails = buildResultDetails(result);
        
        emailService.sendResultDistributionEmails(studentName, examName, resultDetails);
    }
    
    private String buildResultDetails(Result result) {
        return String.format(
                "<p><strong>Score:</strong> %.2f / %d</p>" +
                "<p><strong>Percentage:</strong> %.2f%%</p>" +
                "<p><strong>Grade:</strong> %s</p>",
                result.getTotalScore(), result.getTotalPoints(),
                result.getPercentage(), result.getGrade()
        );
    }
    
    private ResultDTO convertToDTO(Result result) {
        ResultDTO dto = new ResultDTO();
        dto.setId(result.getId());
        dto.setStudentId(result.getStudent().getId());
        dto.setStudentMatricNumber(result.getStudent().getMatricNumber());
        dto.setStudentName(result.getStudent().getFullName());
        dto.setExamId(result.getExam().getId());
        dto.setExamName(result.getExam().getExamName());
        dto.setExamType(result.getExam().getExamType());
        dto.setObjectiveScore(result.getObjectiveScore());
        dto.setTotalObjectivePoints(result.getTotalObjectivePoints());
        dto.setEssayScore(result.getEssayScore());
        dto.setTotalEssayPoints(result.getTotalEssayPoints());
        dto.setTotalScore(result.getTotalScore());
        dto.setTotalPoints(result.getTotalPoints());
        dto.setPercentage(result.getPercentage());
        dto.setGrade(result.getGrade());
        dto.setStatus(result.getStatus());
        dto.setSubmittedAt(result.getSubmittedAt());
        dto.setGradedAt(result.getGradedAt());
        dto.setVarianceFlagged(result.getVarianceFlagged());
        return dto;
    }
}
