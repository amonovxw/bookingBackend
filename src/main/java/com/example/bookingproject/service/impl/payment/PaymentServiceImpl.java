package com.example.bookingproject.service.impl.payment;

import com.example.bookingproject.dto.PaymentDto;
import com.example.bookingproject.entity.Booking;
import com.example.bookingproject.entity.Payment;
import com.example.bookingproject.repository.BookingRepository;
import com.example.bookingproject.repository.PaymentRepository;
import com.example.bookingproject.service.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Override
    public List<PaymentDto> findAll() {
        return paymentRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentDto findById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
        return mapToDto(payment);
    }

    @Override
    public PaymentDto createPayment(PaymentDto paymentDto) {
        Payment payment = new Payment();
        payment.setAmount(paymentDto.getAmount());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());
        payment.setPaymentDate(paymentDto.getPaymentDate());
        payment.setStatus(paymentDto.getStatus());

        Booking booking = bookingRepository.findById(paymentDto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found with id " + paymentDto.getBookingId()));

        payment.setBooking(booking);
        Payment savedPayment = paymentRepository.save(payment);

        return mapToDto(savedPayment);
    }

    @Override
    public PaymentDto updatePayment(Long id, PaymentDto paymentDto) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));

        payment.setAmount(paymentDto.getAmount());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());
        payment.setPaymentDate(paymentDto.getPaymentDate());
        payment.setStatus(paymentDto.getStatus());

        if (paymentDto.getBookingId() != null) {
            Booking booking = bookingRepository.findById(paymentDto.getBookingId())
                    .orElseThrow(() -> new RuntimeException("Booking not found with id " + paymentDto.getBookingId()));
            payment.setBooking(booking);
        }

        Payment updatedPayment = paymentRepository.save(payment);
        return mapToDto(updatedPayment);
    }

    @Override
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    private PaymentDto mapToDto(Payment payment) {
        PaymentDto dto = new PaymentDto();
        dto.setId(payment.getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setStatus(payment.getStatus());
        dto.setBookingId(payment.getBooking().getId());
        return dto;
    }
}
