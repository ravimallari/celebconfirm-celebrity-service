package com.celebconfirm.celebrityservice.services.booking;

import com.celebconfirm.celebrityservice.dtos.BookingRequestDto;
import com.celebconfirm.celebrityservice.exceptions.BookingNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.InvalidBookingTransitionException;
import com.celebconfirm.celebrityservice.exceptions.InvalidRequestException;
import com.celebconfirm.celebrityservice.exceptions.MarketingCompanyNotFoundException;
import com.celebconfirm.celebrityservice.models.Booking;
import com.celebconfirm.celebrityservice.models.BookingStatus;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.BookingRepo;
import com.celebconfirm.celebrityservice.repos.BookingStatusCount;
import com.celebconfirm.celebrityservice.repos.CelebrityRepo;
import com.celebconfirm.celebrityservice.repos.MarketingCompanyRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class StorageBookingService implements IBookingService {

    private final BookingRepo bookingRepo;
    private final CelebrityRepo celebrityRepo;
    private final MarketingCompanyRepo marketingCompanyRepo;

    public StorageBookingService(BookingRepo bookingRepo, CelebrityRepo celebrityRepo,
                                 MarketingCompanyRepo marketingCompanyRepo) {
        this.bookingRepo = bookingRepo;
        this.celebrityRepo = celebrityRepo;
        this.marketingCompanyRepo = marketingCompanyRepo;
    }

    @Override
    @Transactional
    public Booking createBooking(BookingRequestDto request) {
        validate(request);
        Booking booking = new Booking();
        booking.setCelebrity(celebrityRepo.findById(request.getCelebrityId())
                .orElseThrow(() -> new InvalidRequestException("Unknown celebrity " + request.getCelebrityId())));
        booking.setMarketingCompany(marketingCompanyRepo.findById(request.getMarketingCompanyId())
                .orElseThrow(() -> new InvalidRequestException("Unknown marketing company " + request.getMarketingCompanyId())));
        booking.setEventDate(request.getEventDate());
        booking.setStartTime(request.getStartTime());
        booking.setDurationHours(request.getDurationHours());
        booking.setQuotedPrice(request.getQuotedPrice());
        booking.setNotes(request.getNotes());
        booking.setBookingStatus(BookingStatus.REQUESTED);
        booking.setStatus(Status.ACTIVE);
        return bookingRepo.save(booking);
    }

    @Override
    public Booking getBookingById(UUID id) {
        return bookingRepo.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
    }

    @Override
    public List<Booking> getBookings(BookingStatus status) {
        return status == null ? bookingRepo.findAll() : bookingRepo.findByBookingStatus(status);
    }

    @Override
    @Transactional
    public Booking changeStatus(UUID id, BookingStatus next) {
        // TODO: allow only the booked celebrity or company once authentication exists
        Booking booking = getBookingById(id);
        if (!booking.getBookingStatus().canMoveTo(next)) {
            throw new InvalidBookingTransitionException(booking.getBookingStatus(), next);
        }
        booking.setBookingStatus(next);
        return bookingRepo.save(booking);
    }

    @Override
    public List<Booking> getBookingsForCelebrity(UUID celebrityId, BookingStatus status) {
        requireCelebrity(celebrityId);
        return status == null ? bookingRepo.findByCelebrity_Id(celebrityId)
                : bookingRepo.findByCelebrity_IdAndBookingStatus(celebrityId, status);
    }

    @Override
    public List<Booking> getBookingsForCompany(UUID companyId, BookingStatus status) {
        if (!marketingCompanyRepo.existsById(companyId)) {
            throw new MarketingCompanyNotFoundException(companyId);
        }
        return bookingRepo.findForCompany(companyId, status);
    }

    @Override
    public List<BookingStatusCount> getBookingSummary(UUID celebrityId) {
        requireCelebrity(celebrityId);
        return bookingRepo.countByStatusForCelebrity(celebrityId);
    }

    @Override
    public List<Booking> getBookingsBetween(LocalDate from, LocalDate to) {
        if (from.isAfter(to)) {
            throw new InvalidRequestException("'from' must not be after 'to'");
        }
        return bookingRepo.findBetween(from, to);
    }

    private void requireCelebrity(UUID celebrityId) {
        if (!celebrityRepo.existsById(celebrityId)) {
            throw new CelebrityNotFoundException(celebrityId);
        }
    }

    private void validate(BookingRequestDto request) {
        if (request.getCelebrityId() == null || request.getMarketingCompanyId() == null) {
            throw new InvalidRequestException("celebrityId and marketingCompanyId are required");
        }
        if (request.getEventDate() == null || request.getEventDate().isBefore(LocalDate.now())) {
            throw new InvalidRequestException("Event date is required and must not be in the past");
        }
        if (request.getStartTime() == null) {
            throw new InvalidRequestException("Start time is required");
        }
        if (request.getDurationHours() == null || request.getDurationHours() < 1 || request.getDurationHours() > 24) {
            throw new InvalidRequestException("Duration must be between 1 and 24 hours");
        }
        if (request.getQuotedPrice() == null || request.getQuotedPrice() <= 0) {
            throw new InvalidRequestException("Quoted price must be greater than 0");
        }
    }
}
