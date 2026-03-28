package models;

public class Feedback {
    private String feedbackId;
    private String restaurantId;
    private String userId;
    private String comment;
    private double rating;
    private static Integer counter = 0;

    public Feedback(String restaurantId, String userId, String comment, double rating) {
        this.feedbackId = (++counter).toString();
        this.restaurantId = restaurantId;
        this.userId = userId;
        this.comment = comment;
        this.rating = rating;
    }

    public String getFeedbackId() {
        return feedbackId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public String getUserId() {
        return userId;
    }

    public String getComment() {
        return comment;
    }

    public double getRating() {
        return rating;
    }
}
