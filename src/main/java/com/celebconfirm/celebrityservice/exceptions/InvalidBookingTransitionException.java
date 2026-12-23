package com.celebconfirm.celebrityservice.exceptions;

import com.celebconfirm.celebrityservice.models.BookingStatus;

public class InvalidBookingTransitionException extends RuntimeException {

    public InvalidBookingTransitionException(BookingStatus from, BookingStatus to) {
        super("Booking cannot move from " + from + " to " + to);
    }
}
