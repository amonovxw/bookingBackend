package com.example.bookingproject.service.impl.room;

import com.example.bookingproject.dto.RoomDto;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.entity.Room;
import com.example.bookingproject.repository.RoomRepository;
import com.example.bookingproject.service.service.room.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Override
    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    @Override
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    @Override
    public RoomDto createRoom(RoomDto roomDto) {
        Room room = new Room();
        room.setRoomNumber(roomDto.getRoomNumber());
        room.setPricePerNight(Double.parseDouble(roomDto.getPricePerNight()));
        room.setCapacity(roomDto.getCapacity());
        room.setAvailable(roomDto.getAvailable());
        room.setHotel(roomDto.getHotelId());

        Room savedRoom = roomRepository.save(room);
        roomDto.setBookings(savedRoom.getBookings());
        roomDto.setImages(savedRoom.getImages());
        return roomDto;
    }

    @Override
    public RoomDto updateRoom(Long id, RoomDto roomDto) {
        Room room = roomRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Room not found with id " + id)
        );

        room.setRoomNumber(roomDto.getRoomNumber());
        room.setPricePerNight(Double.parseDouble(roomDto.getPricePerNight()));
        room.setCapacity(roomDto.getCapacity());
        room.setAvailable(roomDto.getAvailable());
        room.setHotel(roomDto.getHotelId());

        Room updatedRoom = roomRepository.save(room);
        roomDto.setBookings(updatedRoom.getBookings());
        roomDto.setImages(updatedRoom.getImages());
        return roomDto;
    }

    @Override
    public Hotel findById(Long id) {
        Room room = roomRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Room not found with id " + id)
        );
        return room.getHotel();
    }

}
