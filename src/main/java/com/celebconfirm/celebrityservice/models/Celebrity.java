package com.celebconfirm.celebrityservice.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Celebrity extends BaseModel {
    private String name;
    private String bio;
    private String city;
    private Double baseRatePerHour;
    private String profileImageUrl;
    private CelebrityCategory category;
}
