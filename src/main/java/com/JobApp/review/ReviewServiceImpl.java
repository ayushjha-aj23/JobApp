package com.JobApp.review;


import com.JobApp.company.Company;
import com.JobApp.company.CompanyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    // Constructor Injection
    private final ReviewRepository reviewRepository;
    private final CompanyService companyService;
    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }


    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findByCompanyId(companyId); // Custom Method created in reviewRepository
    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        return reviewRepository
                .findByCompanyIdAndId(companyId, reviewId) // Custom Method created in reviewRepository
                .orElse(null);
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
        // Get the Company by getCompanyById
        Company company = companyService.getCompanyById(companyId);
        if(company!=null){
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }


    @Override
    @Transactional
    public boolean updateReviewById(Long companyId, Long reviewId, Review updatedReview) {
        Review existingReview = reviewRepository
                .findByIdAndCompany_Id(reviewId, companyId) // Custom Method created in reviewRepository
                .orElse(null);

        if (existingReview == null) {
            return false;
        }

        existingReview.setTitle(updatedReview.getTitle());
        existingReview.setDescription(updatedReview.getDescription());
        existingReview.setRating(updatedReview.getRating());

        reviewRepository.save(existingReview);
        return true;
    }

    @Override
    public boolean deleteReviewById(Long companyId, Long reviewId) {
        // Check whether Company and Review exist
        if((companyService.getCompanyById(companyId)!=null) && reviewRepository.existsById(reviewId)){
            // Fetch the Review
            Review review = reviewRepository.findById(reviewId).orElse(null);
            // Since you already checked existsById(), this second lookup is redundant in normal execution.
            Company company = review.getCompany(); // Retrieves the Company associated with this Review.
            company.getReviews().remove(review); // Removes the Review object from the Company's in-memory reviews list.
            review.setCompany(null); // Break the relationship - Sets the Review's Company reference to null. (Bi-directional)
            companyService.updateCompanyById(companyId, company); // Calls the Company service to update the Company.
            reviewRepository.deleteById(reviewId); // Deletes the Review record from the database and returns true.
            return true;
        }else{
            return false;
        }
    }
}


/*
@Transactional
@Override
public boolean deleteReviewById(Long companyId, Long reviewId) {

    Company company = companyService.getCompanyById(companyId);

    if (company == null) {
        return false;
    }

    Review review = reviewRepository.findById(reviewId)
            .orElse(null);

    if (review == null ||
            review.getCompany() == null ||
            !review.getCompany().getId().equals(companyId)) {
        return false;
    }

    company.getReviews().remove(review);
    review.setCompany(null);

    reviewRepository.delete(review);

    return true;
}
 */