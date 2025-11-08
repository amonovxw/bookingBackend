package com.example.bookingproject.dto;

import com.example.bookingproject.entity.Booking;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.entity.Image;
import lombok.Data;

import java.util.List;

@Data
public class RoomDto {
    private String roomNumber;
    private String pricePerNight;
    private Integer capacity;
    private Boolean available;
    private Hotel hotelId;
    private List<Booking> bookings;
    private List<Image> images;
}
