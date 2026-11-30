package com.JobApp.review;

import java.util.List;

public interface ReviewService {
    List<Review> getAllReviews(Long companyId);
    Review getReviewById(Long companyId, Long reviewId);
    boolean createReview(Long companyId, Review review);
    boolean updateReviewById(Long companyId, Long reviewId, Review UpdatedReview);
    boolean deleteReviewById(Long companyId, Long reviewId);
}
