package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.CelebrityDto;
import com.celebconfirm.celebrityservice.mappers.CelebrityMapper;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.services.ICategoryService;
import com.celebconfirm.celebrityservice.services.ICelebrityService;
import com.celebconfirm.celebrityservice.exceptions.CategoryNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.InvalidRequestException;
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
            throw new InvalidRequestException("Celebrity id must be positive");
        }
        return ResponseEntity.ok(from(celebrityService.getCelebrityById(id)));
    }

    @PostMapping
    public ResponseEntity<CelebrityDto> createCelebrity(@RequestBody CelebrityDto dto) {
        Celebrity created = celebrityService.createCelebrity(from(dto));
        return ResponseEntity.created(URI.create("/celebrities/" + created.getId())).body(from(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CelebrityDto> replaceCelebrity(@PathVariable Long id, @RequestBody CelebrityDto dto) {
        return ResponseEntity.ok(from(celebrityService.replaceCelebrity(id, from(dto))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCelebrity(@PathVariable Long id) {
        celebrityService.deleteCelebrity(id);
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
            try {
                celebrity.setCategory(categoryService.getCategoryById(dto.getCategory().getId()));
            } catch (CategoryNotFoundException e) {
                throw new InvalidRequestException("Unknown category " + dto.getCategory().getId());
            }
        }
        return celebrity;
    }

    private CelebrityDto from(Celebrity celebrity) {
        return CelebrityMapper.toDto(celebrity);
    }
}
