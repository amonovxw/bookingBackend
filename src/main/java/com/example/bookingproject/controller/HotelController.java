package com.example.bookingproject.controller;

import com.example.bookingproject.dto.HotelDto;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.service.service.hotel.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping("/get")
    public HttpEntity<?> getAllHotels() {
        List<Hotel> all = hotelService.findAll();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addHotel(@RequestBody HotelDto hotelDto) {
        Hotel hotel = hotelService.create(hotelDto);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteHotel(@PathVariable Long id) {
        hotelService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/get-one/{id}")
    public HttpEntity<?> getHotel(@PathVariable Long id) {
        Hotel hotel = hotelService.findById(id);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public HttpEntity<?> updateHotel(@PathVariable Long id, @RequestBody HotelDto hotelDto) {
        Hotel hotel = hotelService.update(id, hotelDto);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

}
