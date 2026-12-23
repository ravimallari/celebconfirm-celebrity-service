package com.celebconfirm.celebrityservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MarketingCompanyDto {
    private UUID id;
    private String name;
    private String email;
    private String industry;
    private String website;
    private String contactPerson;
    private String contactPhone;
    private String location;
    private String description;
    private Integer employeeCount;
}
