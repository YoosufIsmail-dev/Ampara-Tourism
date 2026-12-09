package com.ampara.tourism.controller;

import com.ampara.tourism.entity.Facility;
import com.ampara.tourism.repository.FacilityRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/facilities")
public class FacilityController {
    private final FacilityRepository facilityRepository;

    public FacilityController(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    @GetMapping
    public List<Facility> getFacilities(@RequestParam(required = false) String town) {
        if (town != null) {
            // ⭐ இங்கே findByTownIgnoreCase என்று மாற்றப்பட்டுள்ளது
            return facilityRepository.findByTownIgnoreCase(town);
        }
        return facilityRepository.findAll();
    }
}