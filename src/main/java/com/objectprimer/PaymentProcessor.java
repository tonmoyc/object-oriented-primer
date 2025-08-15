package com.objectprimer;

public interface PaymentProcessor {
    void processPayment(double amount);
    String getPaymentType();
}
