package com.ampara.tourism.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "facilities")
public class Facility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type; 
    private String town;
    private String address;
    private Double latitude;
    private Double longitude;
    private String contactNumber;

    // ✅ இங்கே தான் மாற்றம் செய்யப்பட்டுள்ளது (255 -> 1000)
    @Column(length = 1000) 
    private String imageUrl; 

    public Facility() {}


    public Facility(String name, String type, String town, String address, Double latitude, Double longitude, String contactNumber) {
        this.name = name;
        this.type = type;
        this.town = town;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.contactNumber = contactNumber;
    }

    public Facility(String name, String type, String town, String address, Double latitude, Double longitude, String contactNumber, String imageUrl) {
        this.name = name;
        this.type = type;
        this.town = town;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.contactNumber = contactNumber;
        this.imageUrl = imageUrl;
    }


    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTown() { return town; }
    public void setTown(String town) { this.town = town; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}