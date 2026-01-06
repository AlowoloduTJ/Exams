package com.cems.service;

import com.cems.dto.ExamDTO;
import com.cems.exception.InsufficientQuestionsException;
import com.cems.model.Exam;
import com.cems.model.Question;
import com.cems.model.Subject;
import com.cems.repository.ExamRepository;
import com.cems.repository.QuestionRepository;
import com.cems.repository.SubjectRepository;
import com.cems.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExamService {
    
    @Autowired
    private ExamRepository examRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private SubjectRepository subjectRepository;
    
    @Autowired
    private QuestionService questionService;
    
    public Page<ExamDTO> getAllExams(Pageable pageable) {
        return examRepository.findAll(pageable)
                .map(this::convertToDTO);
    }
    
    public ExamDTO getExamById(Long id) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        return convertToDTO(exam);
    }
    
    public ExamDTO createExam(ExamDTO dto) {
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        
        // Validate minimum questions
        questionService.validateMinimumQuestions(dto.getSubjectId());
        
        Exam exam = new Exam();
        exam.setExamName(dto.getExamName());
        exam.setExamType(dto.getExamType());
        exam.setSubject(subject);
        exam.setStartTime(dto.getStartTime());
        exam.setEndTime(dto.getEndTime());
        exam.setDurationMinutes(dto.getDurationMinutes());
        exam.setTotalQuestions(dto.getTotalQuestions());
        exam.setTotalPoints(dto.getTotalPoints());
        exam.setStatus(Constants.EXAM_STATUS_SCHEDULED);
        exam.setRandomizeQuestions(dto.isRandomizeQuestions());
        
        Exam saved = examRepository.save(exam);
        return convertToDTO(saved);
    }
    
    public List<Question> getRandomizedQuestions(Long examId, int count) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        
        List<Question> allQuestions = questionRepository.findBySubjectId(
                exam.getSubject().getId());
        
        if (allQuestions.size() < count) {
            count = allQuestions.size();
        }
        
        if (exam.getRandomizeQuestions()) {
            // Shuffle and take first 'count' questions
            java.util.Collections.shuffle(allQuestions);
        }
        
        return allQuestions.subList(0, count);
    }
    
    private ExamDTO convertToDTO(Exam exam) {
        ExamDTO dto = new ExamDTO();
        dto.setId(exam.getId());
        dto.setExamName(exam.getExamName());
        dto.setExamType(exam.getExamType());
        dto.setSubjectId(exam.getSubject().getId());
        dto.setStartTime(exam.getStartTime());
        dto.setEndTime(exam.getEndTime());
        dto.setDurationMinutes(exam.getDurationMinutes());
        dto.setTotalQuestions(exam.getTotalQuestions());
        dto.setTotalPoints(exam.getTotalPoints());
        dto.setStatus(exam.getStatus());
        dto.setRandomizeQuestions(exam.getRandomizeQuestions());
        dto.setCreatedAt(exam.getCreatedAt());
        dto.setUpdatedAt(exam.getUpdatedAt());
        return dto;
    }
}
