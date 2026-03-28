package service;

import models.Customer;

public class LoyaltyService implements ILoyaltyService{

    public void addReservationPoints(Customer customer) {
        customer.setLoyaltyPoints(customer.getLoyaltyPoints()+10);
        System.out.println("*---- +10 Loyalty Points Earned ----*\n");
    }

    public void addPaymentPoints(Customer customer, double amount) {
        int points = (int)(amount/100)*5;
        customer.setLoyaltyPoints(customer.getLoyaltyPoints() + points);
        System.out.println("*----  +"+ points + " Loyalty Points Earned! ----*\n");
    }

    public void addFeedbackPoints(Customer customer) {
        customer.setLoyaltyPoints(customer.getLoyaltyPoints() + 5);
        System.out.println("*---- +5 Loyalty Points Earned! *----\n");
    }

    public double redeemPoints(Customer customer) {
        int points=customer.getLoyaltyPoints();
        if(points>=200){
            customer.setLoyaltyPoints(points-200);
            return 300;
        }else if(points>=100) {
            customer.setLoyaltyPoints(points-100);
            return 120;
        }else if(points>=50){
            customer.setLoyaltyPoints(points-50);
            return 50;
        }
        return 0;
    }
}
