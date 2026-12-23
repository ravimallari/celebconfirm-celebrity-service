package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(UUID id) {
        super("Booking " + id + " not found");
    }
}
