package com.ampara.tourism.repository;

import com.ampara.tourism.entity.Hotel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    // ✅ @EntityGraph சேர்த்தால் Gallery-யும் சேர்த்து Load ஆகும் (பிழை வராது)
    @Override
    @EntityGraph(attributePaths = {"gallery"})
    List<Hotel> findAll();

    @EntityGraph(attributePaths = {"gallery"})
    List<Hotel> findByTownIgnoreCase(String town);

    List<Hotel> findByLatitudeBetweenAndLongitudeBetween(double latMin, double latMax, double lonMin, double lonMax);
    List<Hotel> findByTownIgnoreCaseAndLatitudeIsNotNullAndLongitudeIsNotNull(String town);
}