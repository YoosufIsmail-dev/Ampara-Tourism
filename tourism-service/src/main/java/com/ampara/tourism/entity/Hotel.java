package com.ampara.tourism.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "hotels")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nameTa; // தமிழ்
    private String nameSi; // ⭐ சிங்களம் (புதிதாக சேர்க்கப்பட்டது)
    
    private String town;
    private String district;
    private Double latitude;
    private Double longitude;
    private Double pricePerNight; 
    private String imageUrl;
    
    private String address;
    private Double rating;
    
    private String description;
    private String descriptionTa; // தமிழ்
    private String descriptionSi; // ⭐ சிங்களம் (புதிதாக சேர்க்கப்பட்டது)

    @JsonIgnore
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HotelImage> gallery = new ArrayList<>();

    public Hotel() {}

    public Hotel(String name, String town, String district, double latitude, double longitude, Double pricePerNight, String imageUrl) {
        this.name = name;
        this.town = town;
        this.district = district;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pricePerNight = pricePerNight;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getNameTa() { return nameTa; }
    public void setNameTa(String nameTa) { this.nameTa = nameTa; }
    public String getNameSi() { return nameSi; } // ⭐ புதிய Getter
    public void setNameSi(String nameSi) { this.nameSi = nameSi; } // ⭐ புதிய Setter
    
    public String getTown() { return town; }
    public void setTown(String town) { this.town = town; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public Double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getDescriptionTa() { return descriptionTa; }
    public void setDescriptionTa(String descriptionTa) { this.descriptionTa = descriptionTa; }
    public String getDescriptionSi() { return descriptionSi; } // ⭐ புதிய Getter
    public void setDescriptionSi(String descriptionSi) { this.descriptionSi = descriptionSi; } // ⭐ புதிய Setter
    
    public List<HotelImage> getGallery() { return gallery; }
    public void setGallery(List<HotelImage> gallery) { this.gallery = gallery; }
}