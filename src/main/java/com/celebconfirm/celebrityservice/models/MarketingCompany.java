package com.celebconfirm.celebrityservice.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class MarketingCompany extends Profile {
    private String industry;
    private String website;
}
