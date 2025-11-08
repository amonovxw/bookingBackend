package com.example.bookingproject.service.impl.review;

import com.example.bookingproject.dto.ReviewDto;
import com.example.bookingproject.entity.Hotel;
import com.example.bookingproject.entity.Review;
import com.example.bookingproject.entity.User;
import com.example.bookingproject.repository.HotelRepository;
import com.example.bookingproject.repository.ReviewRepository;
import com.example.bookingproject.repository.UserRepository;
import com.example.bookingproject.service.service.review.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final HotelRepository hotelRepository;

    @Override
    public List<ReviewDto> findAll() {
        return reviewRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDto findById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id " + id));
        return mapToDto(review);
    }

    @Override
    public ReviewDto createReview(ReviewDto reviewDto) {
        Review review = new Review();
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());
        review.setCreatedAt(new Date());

        User user = userRepository.findById(reviewDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id " + reviewDto.getUserId()));
        Hotel hotel = hotelRepository.findById(reviewDto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found with id " + reviewDto.getHotelId()));

        review.setUser(user);
        review.setHotel(hotel);

        Review savedReview = reviewRepository.save(review);
        return mapToDto(savedReview);
    }

    @Override
    public ReviewDto updateReview(Long id, ReviewDto reviewDto) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id " + id));

        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());

        if (reviewDto.getUserId() != null) {
            User user = userRepository.findById(reviewDto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id " + reviewDto.getUserId()));
            review.setUser(user);
        }

        if (reviewDto.getHotelId() != null) {
            Hotel hotel = hotelRepository.findById(reviewDto.getHotelId())
                    .orElseThrow(() -> new RuntimeException("Hotel not found with id " + reviewDto.getHotelId()));
            review.setHotel(hotel);
        }

        Review updatedReview = reviewRepository.save(review);
        return mapToDto(updatedReview);
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    private ReviewDto mapToDto(Review review) {
        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setCreatedAt(review.getCreatedAt());
        dto.setUserId(review.getUser().getId());
        dto.setHotelId(review.getHotel().getId());
        return dto;
    }
}
