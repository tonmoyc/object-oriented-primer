package com.objectprimer;

public class CreditCardProcessor implements PaymentProcessor {

    private String cardNumber;

    public CreditCardProcessor(String cardNumber) {
        this.cardNumber = cardNumber;
        System.out.println("Credit card processor initialized for card: ****" +
                cardNumber.substring(cardNumber.length() - 4));
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
        System.out.println("Validating card number...");
        System.out.println("Contacting bank...");
        System.out.println("Credit card payment completed!");
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }

}
