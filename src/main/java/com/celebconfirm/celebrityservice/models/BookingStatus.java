package com.celebconfirm.celebrityservice.models;

public enum BookingStatus {
    REQUESTED, ACCEPTED, REJECTED, CANCELLED;

    public boolean canMoveTo(BookingStatus next) {
        return switch (this) {
            case REQUESTED -> next == ACCEPTED || next == REJECTED || next == CANCELLED;
            case ACCEPTED -> next == CANCELLED;
            case REJECTED, CANCELLED -> false;
        };
    }
}
