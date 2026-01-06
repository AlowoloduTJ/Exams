package com.cems.repository;

import com.cems.model.Setup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SetupRepository extends JpaRepository<Setup, Long> {
    Optional<Setup> findByConfigKey(String configKey);
}
