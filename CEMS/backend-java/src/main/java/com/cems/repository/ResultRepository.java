package com.cems.repository;

import com.cems.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    Optional<Result> findByStudentIdAndExamId(Long studentId, Long examId);
    List<Result> findByStudentId(Long studentId);
    List<Result> findByExamId(Long examId);
    List<Result> findByStatus(String status);
    List<Result> findByVarianceFlagged(boolean flagged);
}
