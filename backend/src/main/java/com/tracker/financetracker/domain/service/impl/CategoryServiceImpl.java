package com.tracker.financetracker.domain.service.impl;

import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.enums.CategoryType;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.service.interfaces.CategoryService;
import com.tracker.financetracker.dto.CategoryDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryDto> getAllCategories() {
        List<CategoryEntity> categoryEntities = categoryRepository.findAll();

        return categoryEntities.stream()
                .map(EntityToDtoMapper::mapCategoryEntityToDto)
                .toList();
    }

    @Override
    public List<CategoryDto> getAllByCategoryType(CategoryType categoryType) {
        return categoryRepository.findByType(categoryType).stream()
                .map(EntityToDtoMapper::mapCategoryEntityToDto)
                .toList();
    }

    @Override
    public CategoryDto getCategoryById(Integer id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));


        return EntityToDtoMapper.mapCategoryEntityToDto(categoryEntity);
    }

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setName(categoryDto.name());

        CategoryEntity savedCategory = categoryRepository.save(categoryEntity);

        return EntityToDtoMapper.mapCategoryEntityToDto(savedCategory);
    }

    @Override
    public CategoryDto updateCategory(Integer id, CategoryDto categoryDto) {
        CategoryEntity existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));

        existingCategory.setName(categoryDto.name());

        CategoryEntity updatedCategory = categoryRepository.save(existingCategory);

        return EntityToDtoMapper.mapCategoryEntityToDto(updatedCategory);
    }

    @Override
    public void deleteCategory(String categoryName) {
        var category = categoryRepository.findByName(categoryName);
        if (category.isEmpty()) {
            throw new NotFoundException("Category not found with name: " + categoryName);
        }

        categoryRepository.deleteById(category.get().getId());
    }
}
