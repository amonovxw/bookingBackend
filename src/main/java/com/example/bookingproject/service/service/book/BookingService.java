package com.example.bookingproject.service.service.book;

import com.example.bookingproject.dto.BookingDto;

import java.util.List;

public interface BookingService {
    List<BookingDto> findAll();
    BookingDto findById(Long id);
    BookingDto createBooking(BookingDto bookingDto);
    BookingDto updateBooking(Long id, BookingDto bookingDto);
    void deleteBooking(Long id);
}
