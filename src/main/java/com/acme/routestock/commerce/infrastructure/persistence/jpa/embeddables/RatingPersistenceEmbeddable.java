package com.acme.routestock.commerce.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class RatingPersistenceEmbeddable {

    @Column(name = "rating_average")
    private double average;

    @Column(name = "rating_reviews_count")
    private int reviewsCount;

    public RatingPersistenceEmbeddable() {
    }

    public RatingPersistenceEmbeddable(double average, int reviewsCount) {
        this.average = average;
        this.reviewsCount = reviewsCount;
    }

    public double getAverage() { return average; }
    public void setAverage(double average) { this.average = average; }
    public int getReviewsCount() { return reviewsCount; }
    public void setReviewsCount(int reviewsCount) { this.reviewsCount = reviewsCount; }
}
