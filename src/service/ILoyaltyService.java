package service;

import models.Customer;

public interface ILoyaltyService {
    void addReservationPoints(Customer customer);
    void addPaymentPoints(Customer customer, double amount);
    void addFeedbackPoints(Customer customer);
    double redeemPoints(Customer customer);
}
