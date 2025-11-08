package com.example.bookingproject.service.impl.book;

import com.example.bookingproject.dto.BookingDto;
import com.example.bookingproject.entity.Booking;
import com.example.bookingproject.entity.Room;
import com.example.bookingproject.entity.User;
import com.example.bookingproject.repository.BookingRepository;
import com.example.bookingproject.repository.RoomRepository;
import com.example.bookingproject.repository.UserRepository;
import com.example.bookingproject.service.service.book.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    @Override
    public List<BookingDto> findAll() {
        return bookingRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public BookingDto findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id " + id));
        return mapToDto(booking);
    }

    @Override
    public BookingDto createBooking(BookingDto bookingDto) {
        Booking booking = new Booking();
        booking.setCheckInDate(bookingDto.getCheckInDate());
        booking.setCheckOutDate(bookingDto.getCheckOutDate());
        booking.setStatus(bookingDto.getStatus());

        User user = userRepository.findById(bookingDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id " + bookingDto.getUserId()));
        Room room = roomRepository.findById(bookingDto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found with id " + bookingDto.getRoomId()));

        booking.setUser(user);
        booking.setRoom(room);

        Booking savedBooking = bookingRepository.save(booking);
        return mapToDto(savedBooking);
    }

    @Override
    public BookingDto updateBooking(Long id, BookingDto bookingDto) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id " + id));

        booking.setCheckInDate(bookingDto.getCheckInDate());
        booking.setCheckOutDate(bookingDto.getCheckOutDate());
        booking.setStatus(bookingDto.getStatus());

        if (bookingDto.getUserId() != null) {
            User user = userRepository.findById(bookingDto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id " + bookingDto.getUserId()));
            booking.setUser(user);
        }

        if (bookingDto.getRoomId() != null) {
            Room room = roomRepository.findById(bookingDto.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Room not found with id " + bookingDto.getRoomId()));
            booking.setRoom(room);
        }

        Booking updatedBooking = bookingRepository.save(booking);
        return mapToDto(updatedBooking);
    }

    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    private BookingDto mapToDto(Booking booking) {
        BookingDto dto = new BookingDto();
        dto.setId(booking.getId());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setStatus(booking.getStatus());
        dto.setUserId(booking.getUser().getId());
        dto.setRoomId(booking.getRoom().getId());
        return dto;
    }
}
