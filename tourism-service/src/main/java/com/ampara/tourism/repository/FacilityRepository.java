package com.ampara.tourism.repository;

import com.ampara.tourism.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {
    // ⭐ இந்த மெத்தட் தான் கண்ட்ரோலரில் அழைக்கப்படுகிறது
    List<Facility> findByTownIgnoreCase(String town);
}