package com.tracker.financetracker.domain.repository;

import com.tracker.financetracker.domain.entity.ImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<ImageEntity, Long> {
}
