package com.cems.repository;

import com.cems.model.ExamSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExamSessionRepository extends JpaRepository<ExamSession, Long> {
    Optional<ExamSession> findByStudentIdAndExamId(Long studentId, Long examId);
    boolean existsByStudentIdAndExamId(Long studentId, Long examId);
}
