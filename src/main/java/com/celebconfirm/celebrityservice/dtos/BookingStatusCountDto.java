package com.celebconfirm.celebrityservice.dtos;

import com.celebconfirm.celebrityservice.models.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BookingStatusCountDto {
    private BookingStatus status;
    private long total;
}
