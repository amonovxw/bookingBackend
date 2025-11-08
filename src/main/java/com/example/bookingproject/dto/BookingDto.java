package com.example.bookingproject.dto;

import lombok.Data;

import java.util.Date;

@Data
public class BookingDto {
    private Long id;
    private Date checkInDate;
    private Date checkOutDate;
    private String status;
    private Long userId;
    private Long roomId;
}
