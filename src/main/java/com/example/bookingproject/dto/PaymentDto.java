package com.example.bookingproject.dto;

import lombok.Data;

import java.util.Date;

@Data
public class PaymentDto {
    private Long id;
    private Double amount;
    private String paymentMethod;
    private Date paymentDate;
    private String status;
    private Long bookingId;
}
