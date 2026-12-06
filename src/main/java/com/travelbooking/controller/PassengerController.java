package com.travelbooking.controller;

import com.travelbooking.dto.PassengerRequest;
import com.travelbooking.entity.Passenger;
import com.travelbooking.service.PassengerService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @PostMapping
    public Passenger addPassenger(@RequestBody PassengerRequest request) {
        Passenger passenger = new Passenger();
        passenger.setUserId(request.getUserId());
        passenger.setName(request.getName());
        passenger.setBirthDate(request.getBirthDate());
        passenger.setIdentityNumber(request.getIdentityNumber());
        passenger.setCategory(request.getCategory());

        return passengerService.savePassenger(passenger);
    }

    
    @PutMapping("/{id}")
    public Passenger updatePassenger(
        @PathVariable Integer id,
        @RequestBody PassengerRequest request) {

    Passenger passenger = new Passenger();
    passenger.setUserId(request.getUserId());
    passenger.setName(request.getName());
    passenger.setBirthDate(request.getBirthDate());
    passenger.setIdentityNumber(request.getIdentityNumber());
    passenger.setCategory(request.getCategory());

    return passengerService.updatePassenger(id, passenger);
}


    @DeleteMapping("/{id}")
    public String deletePassenger(@PathVariable Integer id) {
        boolean deleted = passengerService.deletePassenger(id);

        if (deleted) {
            return "Passenger deleted successfully";
        }

        return "Passenger not found";
    }
}
