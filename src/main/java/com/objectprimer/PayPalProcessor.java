package com.objectprimer;

public class PayPalProcessor implements PaymentProcessor {

    private String email;

    public PayPalProcessor(String email) {
        this.email = email;
        System.out.println("PayPal processor initialized for: " + email);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
        System.out.println("Redirecting to PayPal...");
        System.out.println("User authentication required...");
        System.out.println("PayPal payment completed!");
    }

    @Override
    public String getPaymentType() {
        return "PayPal";
    }

}
