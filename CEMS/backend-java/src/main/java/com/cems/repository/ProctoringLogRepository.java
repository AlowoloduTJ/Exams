package com.cems.repository;

import com.cems.model.ProctoringLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProctoringLogRepository extends JpaRepository<ProctoringLog, Long> {
    List<ProctoringLog> findByStudentId(Long studentId);
    List<ProctoringLog> findByExamId(Long examId);
    List<ProctoringLog> findByEventType(String eventType);
}
