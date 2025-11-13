package com.tracker.financetracker.domain.repository;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.enums.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Integer> {
    Optional<CategoryEntity> findByName(String name);

    List<CategoryEntity> findByType(CategoryType categoryType);
}
