package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.CategoryDto;
import com.celebconfirm.celebrityservice.dtos.CelebrityDto;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.services.ICategoryService;
import com.celebconfirm.celebrityservice.services.ICelebrityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/celebrities")
public class CelebrityController {

    private final ICelebrityService celebrityService;
    private final ICategoryService categoryService;

    public CelebrityController(ICelebrityService celebrityService, ICategoryService categoryService) {
        this.celebrityService = celebrityService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CelebrityDto> getAllCelebrities(@RequestParam(required = false) String city) {
        List<CelebrityDto> dtos = new ArrayList<>();
        for (Celebrity celebrity : celebrityService.getAllCelebrities(city)) {
            dtos.add(from(celebrity));
        }
        return dtos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CelebrityDto> getCelebrityById(@PathVariable Long id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Celebrity celebrity = celebrityService.getCelebrityById(id);
        if (celebrity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(from(celebrity));
    }

    @PostMapping
    public ResponseEntity<CelebrityDto> createCelebrity(@RequestBody CelebrityDto dto) {
        Celebrity celebrity = from(dto);
        if (dto.getCategory() != null && celebrity.getCategory() == null) {
            return ResponseEntity.badRequest().build();
        }
        Celebrity created = celebrityService.createCelebrity(celebrity);
        return ResponseEntity.created(URI.create("/celebrities/" + created.getId())).body(from(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CelebrityDto> replaceCelebrity(@PathVariable Long id, @RequestBody CelebrityDto dto) {
        Celebrity celebrity = from(dto);
        if (dto.getCategory() != null && celebrity.getCategory() == null) {
            return ResponseEntity.badRequest().build();
        }
        Celebrity replaced = celebrityService.replaceCelebrity(id, celebrity);
        if (replaced == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(from(replaced));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCelebrity(@PathVariable Long id) {
        if (!celebrityService.deleteCelebrity(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    private Celebrity from(CelebrityDto dto) {
        Celebrity celebrity = new Celebrity();
        celebrity.setName(dto.getName());
        celebrity.setBio(dto.getBio());
        celebrity.setCity(dto.getCity());
        celebrity.setBaseRatePerHour(dto.getBaseRatePerHour());
        celebrity.setProfileImageUrl(dto.getProfileImageUrl());
        if (dto.getCategory() != null && dto.getCategory().getId() != null) {
            celebrity.setCategory(categoryService.getCategoryById(dto.getCategory().getId()));
        }
        return celebrity;
    }

    private CelebrityDto from(Celebrity celebrity) {
        CelebrityDto dto = new CelebrityDto();
        dto.setId(celebrity.getId());
        dto.setName(celebrity.getName());
        dto.setBio(celebrity.getBio());
        dto.setCity(celebrity.getCity());
        dto.setBaseRatePerHour(celebrity.getBaseRatePerHour());
        dto.setProfileImageUrl(celebrity.getProfileImageUrl());
        if (celebrity.getCategory() != null) {
            CelebrityCategory category = celebrity.getCategory();
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setId(category.getId());
            categoryDto.setName(category.getName());
            categoryDto.setDescription(category.getDescription());
            dto.setCategory(categoryDto);
        }
        return dto;
    }
}
