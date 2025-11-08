package com.example.bookingproject.service.service.room;

import com.example.bookingproject.dto.RoomDto;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.entity.Room;

import java.util.List;

public interface RoomService {
    List<Room> findAll();

    void deleteRoom(Long id);

    RoomDto createRoom(RoomDto roomDto);

    RoomDto updateRoom(Long id, RoomDto roomDto);

    Hotel findById(Long id);
}
