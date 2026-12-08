
package com.travelbooking.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
public class Booking {

    @Id
    @Column(name = "booking_id")
    private Integer bookingId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "booking_date")
    private String bookingDate;

    @Column(name = "trip_type")
    private String tripType;

    @Column(name = "status")
    private String status;

    @Column(name = "transport_type")
    private String transportType;

    @Column(name = "travel_class")
    private String travelClass;
}
