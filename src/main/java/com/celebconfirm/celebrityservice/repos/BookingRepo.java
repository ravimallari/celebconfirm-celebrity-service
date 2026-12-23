package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.Booking;
import com.celebconfirm.celebrityservice.models.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepo extends JpaRepository<Booking, UUID> {

    List<Booking> findByBookingStatus(BookingStatus status);

    List<Booking> findByCelebrity_Id(UUID celebrityId);

    List<Booking> findByCelebrity_IdAndBookingStatus(UUID celebrityId, BookingStatus status);

    boolean existsByCelebrity_Id(UUID celebrityId);

    boolean existsByMarketingCompany_Id(UUID companyId);

    @Query("select b from Booking b join fetch b.celebrity join fetch b.marketingCompany "
            + "where b.marketingCompany.id = :companyId and (:status is null or b.bookingStatus = :status)")
    List<Booking> findForCompany(@Param("companyId") UUID companyId, @Param("status") BookingStatus status);

    @Query("select b.bookingStatus as status, count(b) as total from Booking b "
            + "where b.celebrity.id = :id group by b.bookingStatus")
    List<BookingStatusCount> countByStatusForCelebrity(@Param("id") UUID celebrityId);

    @Query(value = "select * from booking where event_date between :from and :to", nativeQuery = true)
    List<Booking> findBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
