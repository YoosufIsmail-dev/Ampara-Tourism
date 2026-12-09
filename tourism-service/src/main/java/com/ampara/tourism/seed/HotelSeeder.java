package com.ampara.tourism.seed;

import com.ampara.tourism.entity.Hotel;
import com.ampara.tourism.repository.HotelRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class HotelSeeder implements CommandLineRunner {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public void run(String... args) throws Exception {
        if (hotelRepository.count() > 0) return;

        ObjectMapper mapper = new ObjectMapper();
        InputStream is = new ClassPathResource("seed/hotels.json").getInputStream();
        List<Hotel> hotels = mapper.readValue(is, new TypeReference<List<Hotel>>() {});

        for (Hotel hotel : hotels) {
            for (var image : hotel.getGallery()) {
                image.setHotel(hotel);
            }
        }

        hotelRepository.saveAll(hotels);
        System.out.println("✅ Seeded " + hotels.size() + " hotels with galleries!");
    }
}