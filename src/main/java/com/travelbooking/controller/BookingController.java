
package com.travelbooking.controller;

import com.travelbooking.dto.BookingRequest;
import com.travelbooking.dto.BookingResponse;
import com.travelbooking.entity.Booking;
import com.travelbooking.repository.BookingRepository;
import com.travelbooking.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final JdbcTemplate jdbcTemplate;

    public BookingController(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            JdbcTemplate jdbcTemplate) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    // POST membuat booking baru
    @PostMapping
    @Transactional
    public BookingResponse createBooking(
            @RequestBody BookingRequest request) {

        if (request.userId() != null
                && !userRepository.existsById(request.userId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        Integer newId = bookingRepository.findMaxBookingId() + 1;

        Booking booking = new Booking();

        booking.setBookingId(newId);
        booking.setUserId(request.userId());
        booking.setBookingDate(request.bookingDate());
        booking.setTripType(request.tripType());
        booking.setStatus(request.status());
        booking.setTransportType(request.transportType());

        booking.setTravelClass(
                request.travelClass() == null
                        || request.travelClass().isBlank()
                        ? "Economy"
                        : request.travelClass()
        );

        Booking savedBooking = bookingRepository.save(booking);

        return BookingResponse.from(savedBooking);
    }

    // GET menampilkan semua booking
    @GetMapping
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingResponse::from)
                .toList();
    }

    // GET booking berdasarkan ID
    @GetMapping("/{id}")
    public BookingResponse getBookingById(
            @PathVariable Integer id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));

        return BookingResponse.from(booking);
    }

    // PUT mengubah booking berdasarkan ID
    @PutMapping("/{id}")
    @Transactional
    public BookingResponse updateBooking(
            @PathVariable Integer id,
            @RequestBody BookingRequest request) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));

        if (request.userId() != null
                && !userRepository.existsById(request.userId())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        booking.setUserId(request.userId());
        booking.setBookingDate(request.bookingDate());
        booking.setTripType(request.tripType());
        booking.setStatus(request.status());
        booking.setTransportType(request.transportType());

        booking.setTravelClass(
                request.travelClass() == null
                        || request.travelClass().isBlank()
                        ? "Economy"
                        : request.travelClass()
        );

        Booking updatedBooking = bookingRepository.save(booking);

        return BookingResponse.from(updatedBooking);
    }

    // DELETE menghapus booking berdasarkan ID
    @DeleteMapping("/{id}")
    @Transactional
    public String deleteBooking(@PathVariable Integer id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                ));

        Integer transactionCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM transactions WHERE booking_id = ?",
                Integer.class,
                id
        );

        if (transactionCount != null && transactionCount > 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Booking cannot be deleted because it has an existing transaction"
            );
        }

        bookingRepository.delete(booking);

        return "Booking with ID " + id + " has been deleted";
    }
}
