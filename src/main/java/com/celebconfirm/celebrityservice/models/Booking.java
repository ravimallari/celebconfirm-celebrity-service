package com.celebconfirm.celebrityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
public class Booking extends BaseModel {
    @ManyToOne(optional = false)
    private Celebrity celebrity;

    @ManyToOne(optional = false)
    private MarketingCompany marketingCompany;

    private LocalDate eventDate;
    private LocalTime startTime;
    private Integer durationHours;
    private Double quotedPrice;

    @Column(length = 1000)
    private String notes;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
}
