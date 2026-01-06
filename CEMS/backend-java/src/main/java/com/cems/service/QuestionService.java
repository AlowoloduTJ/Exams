package com.cems.service;

import com.cems.dto.QuestionDTO;
import com.cems.exception.InsufficientQuestionsException;
import com.cems.model.Admin;
import com.cems.model.Question;
import com.cems.model.Subject;
import com.cems.repository.QuestionRepository;
import com.cems.repository.SubjectRepository;
import com.cems.util.Constants;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuestionService {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private SubjectRepository subjectRepository;
    
    public Page<QuestionDTO> getAllQuestions(Pageable pageable) {
        return questionRepository.findAll(pageable)
                .map(this::convertToDTO);
    }
    
    public List<QuestionDTO> getQuestionsBySubject(Long subjectId) {
        return questionRepository.findBySubjectId(subjectId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public long countQuestionsBySubject(Long subjectId) {
        return questionRepository.countBySubjectId(subjectId);
    }
    
    public void validateMinimumQuestions(Long subjectId) {
        long count = countQuestionsBySubject(subjectId);
        if (count < Constants.MIN_QUESTIONS_THRESHOLD) {
            throw new InsufficientQuestionsException(
                    Constants.MIN_QUESTIONS_THRESHOLD, (int) count);
        }
    }
    
    public QuestionDTO createQuestion(QuestionDTO dto, Long adminId) {
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        
        Question question = new Question();
        question.setQuestionText(dto.getQuestionText());
        question.setOptionA(dto.getOptionA());
        question.setOptionB(dto.getOptionB());
        question.setOptionC(dto.getOptionC());
        question.setOptionD(dto.getOptionD());
        question.setCorrectAnswer(dto.getCorrectAnswer());
        question.setSubject(subject);
        question.setPoints(dto.getPoints() != null ? dto.getPoints() : 1);
        question.setDifficulty(dto.getDifficulty() != null ? dto.getDifficulty() : "MEDIUM");
        
        // Set createdBy if needed
        Question saved = questionRepository.save(question);
        return convertToDTO(saved);
    }
    
    public void uploadQuestionsFromFile(MultipartFile file, Long subjectId, Long adminId) {
        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new RuntimeException("Invalid file");
        }
        
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        
        List<Question> questions = new ArrayList<>();
        
        try {
            if (filename.endsWith(".xlsx")) {
                questions = parseExcelFile(file, subject);
            } else if (filename.endsWith(".txt")) {
                questions = parseTextFile(file, subject);
            } else {
                throw new RuntimeException("Unsupported file format");
            }
            
            questionRepository.saveAll(questions);
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload questions: " + e.getMessage(), e);
        }
    }
    
    private List<Question> parseExcelFile(MultipartFile file, Subject subject) throws Exception {
        List<Question> questions = new ArrayList<>();
        
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                Question question = new Question();
                question.setQuestionText(getCellValue(row.getCell(0)));
                question.setOptionA(getCellValue(row.getCell(1)));
                question.setOptionB(getCellValue(row.getCell(2)));
                question.setOptionC(getCellValue(row.getCell(3)));
                question.setOptionD(getCellValue(row.getCell(4)));
                question.setCorrectAnswer(getCellValue(row.getCell(5)).toUpperCase());
                question.setSubject(subject);
                question.setPoints(1);
                question.setDifficulty("MEDIUM");
                
                questions.add(question);
            }
        }
        
        return questions;
    }
    
    private List<Question> parseTextFile(MultipartFile file, Subject subject) throws Exception {
        List<Question> questions = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {
            
            String line;
            Question currentQuestion = null;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                if (line.startsWith("Q:")) {
                    if (currentQuestion != null) {
                        questions.add(currentQuestion);
                    }
                    currentQuestion = new Question();
                    currentQuestion.setQuestionText(line.substring(2).trim());
                    currentQuestion.setSubject(subject);
                    currentQuestion.setPoints(1);
                    currentQuestion.setDifficulty("MEDIUM");
                } else if (line.startsWith("A:") && currentQuestion != null) {
                    currentQuestion.setOptionA(line.substring(2).trim());
                } else if (line.startsWith("B:") && currentQuestion != null) {
                    currentQuestion.setOptionB(line.substring(2).trim());
                } else if (line.startsWith("C:") && currentQuestion != null) {
                    currentQuestion.setOptionC(line.substring(2).trim());
                } else if (line.startsWith("D:") && currentQuestion != null) {
                    currentQuestion.setOptionD(line.substring(2).trim());
                } else if (line.startsWith("Correct:") && currentQuestion != null) {
                    currentQuestion.setCorrectAnswer(line.substring(8).trim().toUpperCase());
                }
            }
            
            if (currentQuestion != null) {
                questions.add(currentQuestion);
            }
        }
        
        return questions;
    }
    
    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
    
    private QuestionDTO convertToDTO(Question question) {
        QuestionDTO dto = new QuestionDTO();
        dto.setId(question.getId());
        dto.setQuestionText(question.getQuestionText());
        dto.setOptionA(question.getOptionA());
        dto.setOptionB(question.getOptionB());
        dto.setOptionC(question.getOptionC());
        dto.setOptionD(question.getOptionD());
        dto.setCorrectAnswer(question.getCorrectAnswer());
        dto.setSubjectId(question.getSubject().getId());
        dto.setPoints(question.getPoints());
        dto.setDifficulty(question.getDifficulty());
        dto.setCreatedAt(question.getCreatedAt());
        dto.setUpdatedAt(question.getUpdatedAt());
        return dto;
    }
}
