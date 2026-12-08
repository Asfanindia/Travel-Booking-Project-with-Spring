package com.travelbooking.dto;

import com.travelbooking.entity.Booking;

public record BookingResponse(

    Integer bookingId,

    Integer userId,

    String bookingDate,

    String tripType,

    String status,

    String transportType,

    String travelClass

) {

    public static BookingResponse from(Booking booking) {

        return new BookingResponse(

            booking.getBookingId(),

            booking.getUserId(),

            booking.getBookingDate(),

            booking.getTripType(),

            booking.getStatus(),

            booking.getTransportType(),

            booking.getTravelClass()

        );

    }

}
