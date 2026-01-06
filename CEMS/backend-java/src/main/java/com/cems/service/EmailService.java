package com.cems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.List;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Autowired
    private SetupService setupService;
    
    public void sendSimpleEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
    
    public void sendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);
            
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
    
    public void sendResultDistributionEmails(String studentName, String examName, 
                                            String resultDetails) {
        List<String> recipients = List.of(
                setupService.getConfigValue("vice_chancellor_email"),
                setupService.getConfigValue("registrar_email"),
                setupService.getConfigValue("bursar_email"),
                setupService.getConfigValue("librarian_email"),
                setupService.getConfigValue("faculty_dean_email"),
                setupService.getConfigValue("faculty_exam_officer_email"),
                setupService.getConfigValue("department_exam_officer_email"),
                setupService.getConfigValue("course_lecturer_email"),
                setupService.getConfigValue("dvc_academic_email")
        );
        
        String subject = "Examination Results: " + examName;
        String htmlContent = buildResultEmailHtml(studentName, examName, resultDetails);
        
        for (String recipient : recipients) {
            if (recipient != null && !recipient.isEmpty()) {
                sendHtmlEmail(recipient, subject, htmlContent);
            }
        }
    }
    
    public void sendExaminerNotificationEmail(String examinerEmail, String examinerName,
                                             String studentName, String examName) {
        String subject = "Essay Grading Assignment: " + examName;
        String htmlContent = buildExaminerNotificationHtml(examinerName, studentName, examName);
        sendHtmlEmail(examinerEmail, subject, htmlContent);
    }
    
    private String buildResultEmailHtml(String studentName, String examName, String resultDetails) {
        return "<!DOCTYPE html>" +
                "<html><body>" +
                "<h2>Examination Results</h2>" +
                "<p><strong>Student:</strong> " + studentName + "</p>" +
                "<p><strong>Exam:</strong> " + examName + "</p>" +
                "<div>" + resultDetails + "</div>" +
                "<p>This is an automated notification from CEMS.</p>" +
                "</body></html>";
    }
    
    private String buildExaminerNotificationHtml(String examinerName, String studentName, 
                                                String examName) {
        return "<!DOCTYPE html>" +
                "<html><body>" +
                "<h2>Essay Grading Assignment</h2>" +
                "<p>Dear " + examinerName + ",</p>" +
                "<p>You have been assigned to grade an essay examination.</p>" +
                "<p><strong>Student:</strong> " + studentName + "</p>" +
                "<p><strong>Exam:</strong> " + examName + "</p>" +
                "<p>Please log in to the CEMS system to access the essay for grading.</p>" +
                "<p>Thank you.</p>" +
                "</body></html>";
    }
}
