
package com.travelbooking.dto;

public record BookingRequest(

    Integer userId,

    String bookingDate,

    String tripType,

    String status,

    String transportType,

    String travelClass

) {

}
