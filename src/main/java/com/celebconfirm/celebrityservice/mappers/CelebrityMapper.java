package com.celebconfirm.celebrityservice.mappers;

import com.celebconfirm.celebrityservice.dtos.CategoryDto;
import com.celebconfirm.celebrityservice.dtos.CelebrityDto;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;

public final class CelebrityMapper {

    private CelebrityMapper() {
    }

    public static CelebrityDto toDto(Celebrity celebrity) {
        CelebrityDto dto = new CelebrityDto();
        dto.setId(celebrity.getId());
        dto.setName(celebrity.getName());
        dto.setEmail(celebrity.getEmail());
        dto.setBio(celebrity.getBio());
        dto.setCity(celebrity.getCity());
        dto.setBaseRatePerHour(celebrity.getBaseRatePerHour());
        dto.setProfileImageUrl(celebrity.getProfileImageUrl());
        CelebrityCategory category = celebrity.getCategory();
        if (category != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setId(category.getId());
            categoryDto.setName(category.getName());
            categoryDto.setDescription(category.getDescription());
            dto.setCategory(categoryDto);
        }
        return dto;
    }
}
