package com.JobApp.review;


import com.JobApp.company.Company;
import com.JobApp.company.CompanyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }


    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        return reviewRepository
                .findByCompanyIdAndId(companyId, reviewId)
                .orElse(null);
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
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
                .findByIdAndCompany_Id(reviewId, companyId)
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
        if((companyService.getCompanyById(companyId)!=null) && reviewRepository.existsById(reviewId)){
            Review review = reviewRepository.findById(reviewId).orElse(null);
            Company company = review.getCompany();
            company.getReviews().remove(review);
            review.setCompany(null);
            companyService.updateCompanyById(companyId, company);
            reviewRepository.deleteById(reviewId);
            return true;
        }else{
            return false;
        }
    }
}
