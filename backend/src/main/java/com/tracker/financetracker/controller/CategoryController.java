package com.tracker.financetracker.controller;


import com.tracker.financetracker.controller.advice.ControllerAdviceAnnotation;
import com.tracker.financetracker.domain.enums.CategoryType;
import com.tracker.financetracker.domain.service.interfaces.CategoryService;
import com.tracker.financetracker.dto.CategoryDto;
import com.tracker.financetracker.dto.request.CategoryRequestDto;
import com.tracker.financetracker.utils.mappers.RequestDtoToDtoMapper;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/categories")
@RequiredArgsConstructor
@Log4j2
@ControllerAdviceAnnotation
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        log.info("Got categories/all");
        List<CategoryDto> categories = categoryService.getAllCategories();

        return ResponseEntity.ok(categories);
    }

    @GetMapping("/find/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Integer id) {
        log.info("get category by id: {}", id);
        CategoryDto category = categoryService.getCategoryById(id);

        return ResponseEntity.ok(category);
    }

    @GetMapping("/find/all/{categoryType}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<List<CategoryDto>> findByCategoryType(@PathVariable CategoryType categoryType) {
        return ResponseEntity.ok(categoryService.getAllByCategoryType(categoryType));
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryRequestDto categoryRequestDto) {
        log.info("create new category: {}", categoryRequestDto.name());
        CategoryDto createdCategory = categoryService.createCategory(RequestDtoToDtoMapper.mapCategoryRequestDtoToDto(categoryRequestDto));
        return ResponseEntity.ok(createdCategory);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable Integer id, @RequestBody CategoryRequestDto categoryRequestDto) {
        log.info("Update category: {}", categoryRequestDto.name());
        CategoryDto updatedCategory = categoryService.updateCategory(id, RequestDtoToDtoMapper.mapCategoryRequestDtoToDto(categoryRequestDto));

        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/remove/{categoryName}")
    @PreAuthorize("hasRole('ROLE_User')")
    public ResponseEntity<Void> deleteCategory(@PathVariable String categoryName) {
        log.info("delete category: {}", categoryName);
        categoryService.deleteCategory(categoryName);

        return ResponseEntity.noContent().build();
    }
}



