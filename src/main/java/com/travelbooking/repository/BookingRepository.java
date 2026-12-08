
package com.travelbooking.repository;

import com.travelbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    @Query("SELECT COALESCE(MAX(b.bookingId), 0) FROM Booking b")
    Integer findMaxBookingId();

}
