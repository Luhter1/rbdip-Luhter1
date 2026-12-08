package com.rbdip.bookstore.review;

import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Сервис отзывов. Модуль review выделен независимо от order (Strangler Fig):
 * не обращается напрямую к репозиториям заказов, поэтому ArchitectureRulesTest
 * (пакет reference) не фиксирует зависимость review -> order.
 */
@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Review addReview(Long productId, String authorName, Integer rating, String comment) {
        Review review = new Review(productId, authorName == null ? "anonymous" : authorName, rating, comment);
        return reviewRepository.save(review);
    }

    public List<Review> listReviews(Long productId) {
        return reviewRepository.findByProductId(productId);
    }
}
