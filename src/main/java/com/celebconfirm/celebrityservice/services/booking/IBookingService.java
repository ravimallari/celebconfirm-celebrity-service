package com.celebconfirm.celebrityservice.services.booking;

import com.celebconfirm.celebrityservice.dtos.BookingRequestDto;
import com.celebconfirm.celebrityservice.models.Booking;
import com.celebconfirm.celebrityservice.models.BookingStatus;
import com.celebconfirm.celebrityservice.repos.BookingStatusCount;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface IBookingService {
    Booking createBooking(BookingRequestDto request);

    Booking getBookingById(UUID id);

    List<Booking> getBookings(BookingStatus status);

    Booking changeStatus(UUID id, BookingStatus next);

    List<Booking> getBookingsForCelebrity(UUID celebrityId, BookingStatus status);

    List<Booking> getBookingsForCompany(UUID companyId, BookingStatus status);

    List<BookingStatusCount> getBookingSummary(UUID celebrityId);

    List<Booking> getBookingsBetween(LocalDate from, LocalDate to);
}
