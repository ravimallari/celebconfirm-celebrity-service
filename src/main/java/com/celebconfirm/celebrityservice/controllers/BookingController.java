package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.BookingDto;
import com.celebconfirm.celebrityservice.dtos.BookingRequestDto;
import com.celebconfirm.celebrityservice.dtos.BookingStatusCountDto;
import com.celebconfirm.celebrityservice.dtos.ProfileSummaryDto;
import com.celebconfirm.celebrityservice.models.Booking;
import com.celebconfirm.celebrityservice.models.BookingStatus;
import com.celebconfirm.celebrityservice.services.booking.IBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
public class BookingController {

    private final IBookingService bookingService;

    public BookingController(IBookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public ResponseEntity<BookingDto> createBooking(@RequestBody BookingRequestDto request) {
        Booking created = bookingService.createBooking(request);
        return ResponseEntity.created(URI.create("/bookings/" + created.getId())).body(from(created));
    }

    @GetMapping("/bookings/{id}")
    public BookingDto getBookingById(@PathVariable UUID id) {
        return from(bookingService.getBookingById(id));
    }

    @GetMapping("/bookings")
    public List<BookingDto> getBookings(@RequestParam(required = false) BookingStatus status) {
        return from(bookingService.getBookings(status));
    }

    @GetMapping("/bookings/between")
    public List<BookingDto> getBookingsBetween(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        return from(bookingService.getBookingsBetween(from, to));
    }

    @PostMapping("/bookings/{id}/accept")
    public BookingDto accept(@PathVariable UUID id) {
        return from(bookingService.changeStatus(id, BookingStatus.ACCEPTED));
    }

    @PostMapping("/bookings/{id}/reject")
    public BookingDto reject(@PathVariable UUID id) {
        return from(bookingService.changeStatus(id, BookingStatus.REJECTED));
    }

    @PostMapping("/bookings/{id}/cancel")
    public BookingDto cancel(@PathVariable UUID id) {
        return from(bookingService.changeStatus(id, BookingStatus.CANCELLED));
    }

    @GetMapping("/celebrities/{id}/bookings")
    public List<BookingDto> getCelebrityBookings(@PathVariable UUID id,
                                                 @RequestParam(required = false) BookingStatus status) {
        return from(bookingService.getBookingsForCelebrity(id, status));
    }

    @GetMapping("/marketing-companies/{id}/bookings")
    public List<BookingDto> getCompanyBookings(@PathVariable UUID id,
                                               @RequestParam(required = false) BookingStatus status) {
        return from(bookingService.getBookingsForCompany(id, status));
    }

    @GetMapping("/celebrities/{id}/booking-summary")
    public List<BookingStatusCountDto> getBookingSummary(@PathVariable UUID id) {
        return bookingService.getBookingSummary(id).stream()
                .map(count -> new BookingStatusCountDto(count.getStatus(), count.getTotal()))
                .toList();
    }

    private List<BookingDto> from(List<Booking> bookings) {
        return bookings.stream().map(this::from).toList();
    }

    private BookingDto from(Booking booking) {
        BookingDto dto = new BookingDto();
        dto.setId(booking.getId());
        dto.setCelebrity(new ProfileSummaryDto(booking.getCelebrity().getId(), booking.getCelebrity().getName()));
        dto.setMarketingCompany(new ProfileSummaryDto(booking.getMarketingCompany().getId(),
                booking.getMarketingCompany().getName()));
        dto.setEventDate(booking.getEventDate());
        dto.setStartTime(booking.getStartTime());
        dto.setDurationHours(booking.getDurationHours());
        dto.setQuotedPrice(booking.getQuotedPrice());
        dto.setNotes(booking.getNotes());
        dto.setBookingStatus(booking.getBookingStatus());
        return dto;
    }
}
