package com.example.bookingproject.dto;

import com.example.bookingproject.entity.Image;
import com.example.bookingproject.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class HotelDto {
    private String name;
    private String address;
    private String city;
    private String description;
    private List<Room> roomList;
    private List<String> imageList;
}
