package com.celebconfirm.celebrityservice.dtos;

import com.celebconfirm.celebrityservice.models.BookingStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
public class BookingDto {
    private UUID id;
    private ProfileSummaryDto celebrity;
    private ProfileSummaryDto marketingCompany;
    private LocalDate eventDate;
    private LocalTime startTime;
    private Integer durationHours;
    private Double quotedPrice;
    private String notes;
    private BookingStatus bookingStatus;
}
