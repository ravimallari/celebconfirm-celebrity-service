package com.celebconfirm.celebrityservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CelebrityDto {
    private UUID id;
    private String name;
    private String email;
    private String bio;
    private String city;
    private Double baseRatePerHour;
    private String profileImageUrl;
    private CategoryDto category;
}
