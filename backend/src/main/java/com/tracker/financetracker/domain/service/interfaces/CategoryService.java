package com.tracker.financetracker.domain.service.interfaces;

import com.tracker.financetracker.domain.enums.CategoryType;
import com.tracker.financetracker.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getAllCategories();

    List<CategoryDto> getAllByCategoryType(CategoryType categoryType);

    CategoryDto getCategoryById(Integer id);

    CategoryDto createCategory(CategoryDto categoryDTO);

    CategoryDto updateCategory(Integer id, CategoryDto categoryDTO);

    void deleteCategory(String categoryName);

}
