package com.tracker.financetracker.service;


import com.tracker.financetracker.domain.entity.CategoryEntity;
import com.tracker.financetracker.domain.enums.CategoryType;
import com.tracker.financetracker.domain.repository.CategoryRepository;
import com.tracker.financetracker.domain.service.impl.CategoryServiceImpl;
import com.tracker.financetracker.dto.CategoryDto;
import com.tracker.financetracker.exceptions.NotFoundException;
import com.tracker.financetracker.utils.mappers.EntityToDtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllCategories_ShouldReturnCorrectSize() {
        when(categoryRepository.findAll()).thenReturn(List.of(new CategoryEntity(), new CategoryEntity()));

        var result = categoryService.getAllCategories();

        assertEquals(2, result.size());
    }

    @Test
    void getAllCategories_ShouldMapEntitiesToDtos() {
        var categoryEntity = new CategoryEntity();
        categoryEntity.setId(1);
        categoryEntity.setName("Test");
        categoryEntity.setType(CategoryType.EXPENSE);

        when(categoryRepository.findAll()).thenReturn(List.of(categoryEntity));

        var expectedDto = EntityToDtoMapper.mapCategoryEntityToDto(categoryEntity);

        var result = categoryService.getAllCategories();

        assertEquals(expectedDto, result.get(0));
    }

    @Test
    void getAllByCategoryType_ShouldReturnCorrectSize() {
        when(categoryRepository.findByType(CategoryType.EXPENSE)).thenReturn(List.of(new CategoryEntity()));

        var result = categoryService.getAllByCategoryType(CategoryType.EXPENSE);

        assertEquals(1, result.size());
    }

    @Test
    void getAllByCategoryType_ShouldFilterCorrectType() {
        var categoryEntity = new CategoryEntity();
        categoryEntity.setType(CategoryType.EXPENSE);

        when(categoryRepository.findByType(CategoryType.EXPENSE)).thenReturn(List.of(categoryEntity));

        var result = categoryService.getAllByCategoryType(CategoryType.EXPENSE);

        assertEquals(CategoryType.EXPENSE, result.get(0).categoryType());
    }

    @Test
    void getCategoryById_ShouldReturnCorrectDto() {
        var categoryEntity = new CategoryEntity();
        categoryEntity.setId(1);
        categoryEntity.setName("Rent");

        when(categoryRepository.findById(1)).thenReturn(Optional.of(categoryEntity));

        var expectedDto = EntityToDtoMapper.mapCategoryEntityToDto(categoryEntity);

        var result = categoryService.getCategoryById(1);

        assertEquals(expectedDto, result);
    }

    @Test
    void getCategoryById_ShouldThrowNotFoundException() {
        when(categoryRepository.findById(1)).thenReturn(Optional.empty());

        var exception = assertThrows(NotFoundException.class, () -> categoryService.getCategoryById(1));
        assertEquals("Category not found with id: 1", exception.getMessage());
    }

    @Test
    void createCategory_ShouldSaveCorrectEntity() {
        var categoryDto = new CategoryDto(CategoryType.INCOME, "Salary");

        when(categoryRepository.save(any())).thenReturn(new CategoryEntity());

        categoryService.createCategory(categoryDto);

        var captor = ArgumentCaptor.forClass(CategoryEntity.class);
        verify(categoryRepository).save(captor.capture());
        assertEquals("Salary", captor.getValue().getName());
    }

    @Test
    void createCategory_ShouldReturnCorrectDto() {
        var categoryDto = new CategoryDto(CategoryType.INCOME, "Salary");

        var savedEntity = new CategoryEntity();
        savedEntity.setId(1);
        savedEntity.setName("Salary");

        when(categoryRepository.save(any())).thenReturn(savedEntity);
        var expectedDto = EntityToDtoMapper.mapCategoryEntityToDto(savedEntity);
        var result = categoryService.createCategory(categoryDto);

        assertEquals(expectedDto, result);
    }

    @Test
    void updateCategory_ShouldUpdateEntityFields() {
        var categoryDto = new CategoryDto(CategoryType.INCOME, "Updated Name");

        var existingEntity = new CategoryEntity();
        existingEntity.setId(1);
        existingEntity.setName("Old Name");

        when(categoryRepository.findById(1)).thenReturn(Optional.of(existingEntity));
        when(categoryRepository.save(existingEntity)).thenReturn(existingEntity);

        categoryService.updateCategory(1, categoryDto);

        assertEquals("Updated Name", existingEntity.getName());
    }

    @Test
    void updateCategory_ShouldThrowNotFoundException_WhenNotFound() {
        var categoryDto = new CategoryDto(CategoryType.INCOME, "Updated Name");

        when(categoryRepository.findById(1)).thenReturn(Optional.empty());

        var exception = assertThrows(NotFoundException.class, () -> categoryService.updateCategory(1, categoryDto));
        assertEquals("Category not found with id: 1", exception.getMessage());
    }

    @Test
    void deleteCategory_ShouldDeleteById() {
        var categoryEntity = new CategoryEntity();
        categoryEntity.setId(1);
        categoryEntity.setName("ToDelete");

        when(categoryRepository.findByName("ToDelete")).thenReturn(Optional.of(categoryEntity));

        categoryService.deleteCategory("ToDelete");

        verify(categoryRepository).deleteById(1);
    }

    @Test
    void deleteCategory_ShouldThrowNotFoundException_WhenNotFound() {
        when(categoryRepository.findByName("NonExistent")).thenReturn(Optional.empty());

        var exception = assertThrows(NotFoundException.class, () -> categoryService.deleteCategory("NonExistent"));

        assertEquals("Category not found with name: NonExistent", exception.getMessage());
    }
}