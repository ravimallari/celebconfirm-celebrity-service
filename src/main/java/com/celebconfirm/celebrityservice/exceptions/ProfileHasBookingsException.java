package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class ProfileHasBookingsException extends RuntimeException {

    public ProfileHasBookingsException(UUID id) {
        super("Profile " + id + " has bookings and cannot be deleted");
    }
}
