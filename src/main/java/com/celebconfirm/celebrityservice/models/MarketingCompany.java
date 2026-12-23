package com.celebconfirm.celebrityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class MarketingCompany extends Profile {
    private String industry;
    private String website;
    private String contactPerson;
    private String contactPhone;
    private String location;

    @Column(length = 1000)
    private String description;

    private Integer employeeCount;
}
