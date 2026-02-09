package com.test.dto;

public class Hotel {

    private String hotelId;
    private String hotelName;
    private String city;

    // Constructors
    public Hotel() {}

    public Hotel(String hotelId, String hotelName, String city) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.city = city;
    }
}
