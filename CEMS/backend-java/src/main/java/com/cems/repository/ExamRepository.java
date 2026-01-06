package com.cems.repository;

import com.cems.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findBySubjectId(Long subjectId);
    List<Exam> findByStatus(String status);
    List<Exam> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    List<Exam> findByFacultyId(Long facultyId);
    List<Exam> findByDepartmentId(Long departmentId);
}
