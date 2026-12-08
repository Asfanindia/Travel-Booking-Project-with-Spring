
package com.travelbooking.controller;

import com.travelbooking.dto.ReviewRequest;
import com.travelbooking.entity.Review;
import com.travelbooking.service.ReviewService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/api/reviews")
    public Review addReview(@RequestBody ReviewRequest request) {
        Review review = new Review();
        review.setUserId(request.getUserId());
        review.setPlaceId(request.getPlaceId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        return reviewService.saveReview(review);
    }

    @GetMapping("/api/places/{id}/reviews")
    public List<Review> getReviewsByPlaceId(@PathVariable Integer id) {
        return reviewService.getReviewsByPlaceId(id);
    }
}
