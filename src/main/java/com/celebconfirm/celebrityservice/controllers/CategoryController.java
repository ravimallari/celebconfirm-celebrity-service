package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.CategoryDto;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.services.ICategoryService;
import com.celebconfirm.celebrityservice.services.ICelebrityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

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

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto dto) {
        CelebrityCategory created = categoryService.createCategory(from(dto));
        return ResponseEntity.created(URI.create("/categories/" + created.getId())).body(from(created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        if (categoryService.getCategoryById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        if (celebrityService.existsByCategoryId(id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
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
