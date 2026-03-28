package models;

import enumaration.PaymentMode;
import enumaration.PaymentStatus;

public class Payment {
    private String paymentId;
    private double amount;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private static int counter = 0;

    public Payment(double amount, PaymentMode method) {
        this.paymentId = String.valueOf(++counter);
        this.amount = amount;
        this.paymentMode = method;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public String getPaymentId() {
        return paymentId;
    }
    public double getAmount() {
        return amount;
    }
    public PaymentStatus getStatus() {
        return paymentStatus;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void makeSucces(){
        this.paymentStatus=PaymentStatus.SUCCESS;
    }
}
