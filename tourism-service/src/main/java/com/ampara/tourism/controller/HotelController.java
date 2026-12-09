package com.ampara.tourism.controller;

import com.ampara.tourism.entity.Hotel;
import com.ampara.tourism.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelRepository hotelRepository;

    @GetMapping
    @Transactional(readOnly = true)
    public List<Hotel> getAllHotels(@RequestParam(required = false) String town) {
        if (town != null && !town.isEmpty()) {
            return hotelRepository.findByTownIgnoreCase(town);
        }
        return hotelRepository.findAll();
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public Hotel getHotelById(@PathVariable Long id) {
        return hotelRepository.findById(id).orElse(null);
    }
}