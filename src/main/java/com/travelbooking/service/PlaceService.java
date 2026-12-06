package com.travelbooking.service;

import com.travelbooking.entity.Place;
import com.travelbooking.repository.PlaceRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    public Place getPlaceById(Integer id) {
        return placeRepository.findById(id).orElse(null);
    }
}