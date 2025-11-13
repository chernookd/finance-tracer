package com.tracker.financetracker.domain.repository;

import com.tracker.financetracker.domain.entity.CodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeEntityRepository extends JpaRepository<CodeEntity, Long> {
}