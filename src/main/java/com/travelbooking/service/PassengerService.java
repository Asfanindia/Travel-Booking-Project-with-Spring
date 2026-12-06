package com.travelbooking.service;

import com.travelbooking.entity.Passenger;
import com.travelbooking.repository.PassengerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    public Passenger getPassengerById(Integer id) {
        return passengerRepository.findById(id).orElse(null);
    }

    public Passenger savePassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    public Passenger updatePassenger(Integer id, Passenger passenger) {
        Passenger existingPassenger = passengerRepository.findById(id).orElse(null);

        if (existingPassenger == null) {
            return null;
        }

        existingPassenger.setUserId(passenger.getUserId());
        existingPassenger.setName(passenger.getName());
        existingPassenger.setBirthDate(passenger.getBirthDate());
        existingPassenger.setIdentityNumber(passenger.getIdentityNumber());
        existingPassenger.setCategory(passenger.getCategory());

        return passengerRepository.save(existingPassenger);
    }

    public boolean deletePassenger(Integer id) {
        if (!passengerRepository.existsById(id)) {
            return false;
        }

        passengerRepository.deleteById(id);
        return true;
    }
}
