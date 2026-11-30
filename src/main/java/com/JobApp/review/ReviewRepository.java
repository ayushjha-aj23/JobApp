package com.JobApp.review;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Custom Method Declaration- Method Implementation is generated at runtime
    List<Review> findByCompanyId(Long companyId);
    Optional<Review> findByCompanyIdAndId(Long companyId, Long id);
    Optional<Review> findByIdAndCompany_Id(Long reviewId, Long companyId);
}
