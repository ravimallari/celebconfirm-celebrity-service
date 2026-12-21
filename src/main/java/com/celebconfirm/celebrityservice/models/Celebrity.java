package com.celebconfirm.celebrityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Celebrity extends BaseModel {
    private String name;

    @Column(length = 1000)
    private String bio;

    private String city;
    private Double baseRatePerHour;
    private String profileImageUrl;

    @ManyToOne
    private CelebrityCategory category;
}
