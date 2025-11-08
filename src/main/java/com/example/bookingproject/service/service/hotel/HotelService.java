package com.example.bookingproject.service.service.hotel;

import com.example.bookingproject.dto.HotelDto;
import com.example.bookingproject.entity.Hotel;

import java.util.List;

public interface HotelService {
    List<Hotel> findAll();

    void deleteById(Long id);

    Hotel findById(Long id);

    Hotel create(HotelDto hotelDto);

    Hotel update(Long id, HotelDto hotelDto);
}
