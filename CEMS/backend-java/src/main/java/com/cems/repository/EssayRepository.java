package com.cems.repository;

import com.cems.model.Essay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EssayRepository extends JpaRepository<Essay, Long> {
    List<Essay> findByStudentId(Long studentId);
    List<Essay> findByExamId(Long examId);
    List<Essay> findByStatus(String status);
    List<Essay> findByVarianceFlagged(boolean flagged);
}
