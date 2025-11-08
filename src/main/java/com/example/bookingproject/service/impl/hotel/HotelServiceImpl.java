package com.example.bookingproject.service.impl.hotel;

import com.example.bookingproject.dto.HotelDto;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.entity.Image;
import com.example.bookingproject.entity.Room;
import com.example.bookingproject.repository.HotelRepository;
import com.example.bookingproject.service.service.hotel.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public List<Hotel> findAll() {
        return hotelRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        hotelRepository.deleteById(id);
    }

    @Override
    public Hotel findById(Long id) {
        return hotelRepository.findById(id).orElse(null);
    }

    @Override
    public Hotel create(HotelDto hotelDto) {
        if (hotelDto.getName() == null || hotelDto.getName().isBlank()) {
            return null;
        }

        Hotel hotel = new Hotel();
        hotel.setName(hotelDto.getName());
        hotel.setCity(hotelDto.getCity());
        hotel.setAddress(hotelDto.getAddress());
        hotel.setDescription(hotelDto.getDescription());

        if (hotelDto.getImageList() != null) {
            List<Room> roomList = hotelDto.getRoomList();
            roomList.forEach(room -> {
                room.setHotel(hotel);
            });
            hotel.setRooms(roomList);
        }

        if (hotelDto.getImageList() != null) {
            List<Image> images = hotelDto.getImageList()
                    .stream()
                    .map(url -> {
                        Image image = new Image();
                        image.setPath(url);
                        image.setHotel(hotel);
                        return image;
                    })
                    .collect(Collectors.toList());
            hotel.setImages(images);
        }
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel update(Long id, HotelDto hotelDto) {
        Hotel existItem = hotelRepository.findById(id).orElse(null);
        if (existItem == null) return null;
        existItem.setName(hotelDto.getName());
        existItem.setCity(hotelDto.getCity());
        existItem.setAddress(hotelDto.getAddress());
        existItem.setDescription(hotelDto.getDescription());
        if (hotelDto.getRoomList() != null) {
            existItem.getRooms().clear();
            hotelDto.getRoomList().forEach(room -> room.setHotel(existItem));
            existItem.setRooms(hotelDto.getRoomList());
        }
        if (hotelDto.getImageList() != null) {
            existItem.getImages().clear();
            List<Image> images = hotelDto.getImageList()
                    .stream()
                    .map(url -> {
                        Image image = new Image();
                        image.setPath(url);
                        image.setHotel(existItem);
                        return image;
                    })
                    .collect(Collectors.toList());
            existItem.setImages(images);
        }
        return hotelRepository.save(existItem);
    }


}
