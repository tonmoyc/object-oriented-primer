package com.objectprimer;

public class PolymorphismTest {

    // This method works with ANY PaymentProcessor implementation
    public static void processOrder(PaymentProcessor processor, double amount) {
        System.out.println("\n--- Processing Order with " + processor.getPaymentType() + " ---");
        processor.processPayment(amount); // Same call, different behavior!
        System.out.println("Order completed using " + processor.getPaymentType());
    }

    public static void main(String[] args) {

        System.out.println("=== Creating Different Payment Processors ===");
        PaymentProcessor creditCard = new CreditCardProcessor("1234567890123456");
        PaymentProcessor paypal = new PayPalProcessor("user@example.com");
        PaymentProcessor bitcoin = new BitcoinProcessor("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa");

        System.out.println("\n=== Same Interface, Different Behavior ===");
        // Same method call, completely different implementations!
        processOrder(creditCard, 99.99);
        processOrder(paypal, 149.99);
        processOrder(bitcoin, 299.99);

        System.out.println("\n=== Polymorphism with Array ===");
        PaymentProcessor[] processors = {creditCard, paypal, bitcoin};
        double[] amounts = {50.0, 75.0, 100.0};

        for (int i = 0; i < processors.length; i++) {
            System.out.println("\nProcessing payment " + (i + 1) + ":");
            processors[i].processPayment(amounts[i]);
        }

        System.out.println("\n=== Runtime Type Detection ===");
        for (PaymentProcessor processor : processors) {
            System.out.println("Processor type: " + processor.getClass().getSimpleName() +
                    " - Payment type: " + processor.getPaymentType());
        }

    }

}
