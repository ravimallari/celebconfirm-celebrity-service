package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.CategoryDto;
import com.celebconfirm.celebrityservice.dtos.CelebrityDto;
import com.celebconfirm.celebrityservice.mappers.CelebrityMapper;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.services.category.ICategoryService;
import com.celebconfirm.celebrityservice.services.celebrity.ICelebrityService;
import com.celebconfirm.celebrityservice.exceptions.CategoryInUseException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final ICategoryService categoryService;
    private final ICelebrityService celebrityService;

    public CategoryController(ICategoryService categoryService, ICelebrityService celebrityService) {
        this.categoryService = categoryService;
        this.celebrityService = celebrityService;
    }

    @GetMapping
    public List<CategoryDto> getAllCategories() {
        List<CategoryDto> dtos = new ArrayList<>();
        for (CelebrityCategory category : categoryService.getAllCategories()) {
            dtos.add(from(category));
        }
        return dtos;
    }

    @GetMapping("/{id}/celebrities")
    public List<CelebrityDto> getCelebritiesByCategory(@PathVariable UUID id) {
        List<CelebrityDto> dtos = new ArrayList<>();
        for (Celebrity celebrity : categoryService.getCelebritiesByCategory(id)) {
            dtos.add(CelebrityMapper.toDto(celebrity));
        }
        return dtos;
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto dto) {
        CelebrityCategory created = categoryService.createCategory(from(dto));
        return ResponseEntity.created(URI.create("/categories/" + created.getId())).body(from(created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id) {
        categoryService.getCategoryById(id);
        if (celebrityService.existsByCategoryId(id)) {
            throw new CategoryInUseException(id);
        }
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    private CelebrityCategory from(CategoryDto dto) {
        CelebrityCategory category = new CelebrityCategory();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return category;
    }

    private CategoryDto from(CelebrityCategory category) {
        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }
}
