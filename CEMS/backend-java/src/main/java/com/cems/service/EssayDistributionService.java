package com.cems.service;

import com.cems.model.Essay;
import com.cems.model.Examiner;
import com.cems.model.EssayScore;
import com.cems.repository.EssayRepository;
import com.cems.repository.ExaminerRepository;
import com.cems.repository.EssayScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class EssayDistributionService {
    
    @Autowired
    private EssayRepository essayRepository;
    
    @Autowired
    private ExaminerRepository examinerRepository;
    
    @Autowired
    private EssayScoreRepository essayScoreRepository;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private VarianceCalculationService varianceService;
    
    public void distributeToExaminers(Long essayId) {
        Essay essay = essayRepository.findById(essayId)
                .orElseThrow(() -> new RuntimeException("Essay not found"));
        
        List<Examiner> allExaminers = examinerRepository.findByStatus("ACTIVE");
        
        if (allExaminers.size() < 3) {
            throw new RuntimeException("Not enough active examiners available");
        }
        
        // Randomize examiners
        Collections.shuffle(allExaminers);
        
        Examiner examiner1 = allExaminers.get(0);
        Examiner examiner2 = allExaminers.get(1);
        Examiner examiner3 = allExaminers.get(2);
        
        essay.setExaminer1(examiner1);
        essay.setExaminer2(examiner2);
        essay.setExaminer3(examiner3);
        essay.setStatus("IN_REVIEW");
        essayRepository.save(essay);
        
        // Send notification emails
        sendExaminerNotifications(essay, examiner1, examiner2, examiner3);
    }
    
    public void checkVarianceAndFlag(Long essayId) {
        Essay essay = essayRepository.findById(essayId)
                .orElseThrow(() -> new RuntimeException("Essay not found"));
        
        List<EssayScore> scores = essayScoreRepository.findByEssayId(essayId);
        
        if (scores.size() < 3) {
            return; // Not all examiners have scored yet
        }
        
        // Get cumulative scores from each examiner (group by examiner ID)
        Map<Long, List<EssayScore>> scoresByExaminer = scores.stream()
                .collect(Collectors.groupingBy(score -> score.getExaminer().getId()));
        
        List<Double> cumulativeScores = scoresByExaminer.values().stream()
                .map(examinerScores -> examinerScores.stream()
                        .mapToDouble(EssayScore::getCumulativeScore)
                        .max()
                        .orElse(0.0))
                .collect(Collectors.toList());
        
        if (cumulativeScores.size() == 3) {
            double variance = varianceService.calculateCoefficientOfVariation(cumulativeScores);
            essay.setVariancePercentage(variance);
            
            if (varianceService.isVarianceExceeded(cumulativeScores)) {
                essay.setVarianceFlagged(true);
                essay.setStatus("FLAGGED");
                // Assign 4th examiner
                assignFourthExaminer(essay);
            } else {
                essay.setStatus("GRADED");
            }
            
            essayRepository.save(essay);
        }
    }
    
    private void assignFourthExaminer(Essay essay) {
        List<Examiner> allExaminers = examinerRepository.findByStatus("ACTIVE");
        List<Long> assignedExaminerIds = List.of(
                essay.getExaminer1().getId(),
                essay.getExaminer2().getId(),
                essay.getExaminer3().getId()
        );
        
        Examiner fourthExaminer = allExaminers.stream()
                .filter(e -> !assignedExaminerIds.contains(e.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No available examiner for re-evaluation"));
        
        essay.setFourthExaminer(fourthExaminer);
        essayRepository.save(essay);
        
        // Notify 4th examiner
        emailService.sendExaminerNotificationEmail(
                fourthExaminer.getEmail(),
                fourthExaminer.getFullName(),
                essay.getStudent().getFullName(),
                essay.getExam().getExamName()
        );
    }
    
    private void sendExaminerNotifications(Essay essay, Examiner e1, Examiner e2, Examiner e3) {
        String studentName = essay.getStudent().getFullName();
        String examName = essay.getExam().getExamName();
        
        emailService.sendExaminerNotificationEmail(e1.getEmail(), e1.getFullName(), studentName, examName);
        emailService.sendExaminerNotificationEmail(e2.getEmail(), e2.getFullName(), studentName, examName);
        emailService.sendExaminerNotificationEmail(e3.getEmail(), e3.getFullName(), studentName, examName);
    }
}
