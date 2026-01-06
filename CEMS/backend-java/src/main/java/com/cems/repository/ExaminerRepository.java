package com.cems.repository;

import com.cems.model.Examiner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExaminerRepository extends JpaRepository<Examiner, Long> {
    Optional<Examiner> findByEmail(String email);
    List<Examiner> findByStatus(String status);
    List<Examiner> findByFacultyId(Long facultyId);
    List<Examiner> findByDepartmentId(Long departmentId);
}
