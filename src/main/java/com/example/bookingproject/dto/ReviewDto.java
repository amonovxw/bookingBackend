package com.example.bookingproject.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ReviewDto {
    private Long id;
    private int rating;
    private String comment;
    private Date createdAt;
    private Long userId;
    private Long hotelId;
}
