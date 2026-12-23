package com.celebconfirm.celebrityservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
public class BookingRequestDto {
    private UUID celebrityId;
    private UUID marketingCompanyId;
    private LocalDate eventDate;
    private LocalTime startTime;
    private Integer durationHours;
    private Double quotedPrice;
    private String notes;
}
