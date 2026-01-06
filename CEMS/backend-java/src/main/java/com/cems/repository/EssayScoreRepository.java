package com.cems.repository;

import com.cems.model.EssayScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EssayScoreRepository extends JpaRepository<EssayScore, Long> {
    List<EssayScore> findByEssayId(Long essayId);
    List<EssayScore> findByExaminerId(Long examinerId);
    List<EssayScore> findByEssayIdAndExaminerId(Long essayId, Long examinerId);
}
