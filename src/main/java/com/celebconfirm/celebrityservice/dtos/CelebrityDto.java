package com.celebconfirm.celebrityservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CelebrityDto {
    private Long id;
    private String name;
    private String bio;
    private String city;
    private Double baseRatePerHour;
    private String profileImageUrl;
    private CategoryDto category;
}
