package com.example.bookingproject.controller;

import com.example.bookingproject.dto.RoomDto;
import com.example.bookingproject.entity.Room;
import com.example.bookingproject.service.service.room.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/room")
@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class RoomController {

    private final RoomService roomService;

    @GetMapping("/get")
    public HttpEntity<?> getAllRooms() {
        List<Room> rooms = roomService.findAll();
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/get-one/{id}")
    public HttpEntity<?> getRoomById(@PathVariable Long id) {
        roomService.findById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addRoom(@RequestBody RoomDto roomDto) {
        RoomDto room = roomService.createRoom(roomDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public HttpEntity<?> updateRoom(@PathVariable Long id, @RequestBody RoomDto roomDto) {
        RoomDto room = roomService.updateRoom(id, roomDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
