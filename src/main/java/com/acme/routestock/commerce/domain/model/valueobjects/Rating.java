package com.acme.routestock.commerce.domain.model.valueobjects;

/**
 * Aggregated rating (Calificacion) of a store: average of 1..5 star reviews.
 *
 * @param average      current average rating (0 when there are no reviews)
 * @param reviewsCount number of reviews received
 */
public record Rating(double average, int reviewsCount) {
    public Rating {
        if (average < 0 || average > 5) {
            throw new IllegalArgumentException("Average rating must be between 0 and 5");
        }
        if (reviewsCount < 0) {
            throw new IllegalArgumentException("Reviews count must not be negative");
        }
    }

    public static Rating empty() {
        return new Rating(0.0, 0);
    }

    /**
     * Returns a new Rating that incorporates an additional 1..5 star score.
     */
    public Rating addScore(int score) {
        if (score < 1 || score > 5) {
            throw new IllegalArgumentException("Score must be between 1 and 5");
        }
        var newCount = reviewsCount + 1;
        var newAverage = ((average * reviewsCount) + score) / newCount;
        return new Rating(newAverage, newCount);
    }

    public boolean isNew() { return reviewsCount == 0; }
}
