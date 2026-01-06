package com.cems.repository;

import com.cems.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findBySubjectId(Long subjectId);
    
    @Query("SELECT COUNT(q) FROM Question q WHERE q.subject.id = :subjectId")
    long countBySubjectId(@Param("subjectId") Long subjectId);
    
    List<Question> findBySubjectIdAndDifficulty(Long subjectId, String difficulty);
}
