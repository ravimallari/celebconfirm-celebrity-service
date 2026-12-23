package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.BookingStatus;

public interface BookingStatusCount {
    BookingStatus getStatus();

    long getTotal();
}
