package com.objectprimer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaymentProcessorTest {

    static class MockPaymentProcessor implements PaymentProcessor {

        private boolean paymentProcessed = false;
        private double lastAmount = 0.0;
        private int callCount = 0;

        @Override
        public void processPayment(double amount) {
            this.paymentProcessed = true;
            this.lastAmount = amount;
            this.callCount++;
        }

        @Override
        public String getPaymentType() {
            return "Mock Payment";
        }

        // Test helper methods
        public boolean wasPaymentProcessed() {
            return paymentProcessed;
        }

        public double getLastAmount() {
            return lastAmount;
        }

        public int getCallCount() {
            return callCount;
        }

    }

    private MockPaymentProcessor mockProcessor;

    @BeforeEach
    void setUp() {
        mockProcessor = new MockPaymentProcessor();
    }

    @Test
    void payment_processor_can_process_payment() {
        // Act
        mockProcessor.processPayment(100.0);

        // Assert
        assertTrue(mockProcessor.wasPaymentProcessed());
        assertEquals(100.0, mockProcessor.getLastAmount());
        assertEquals(1, mockProcessor.getCallCount());
    }

    @Test
    void multiple_payments_are_tracked() {
        // Act
        mockProcessor.processPayment(50.0);
        mockProcessor.processPayment(75.0);

        // Assert
        assertEquals(75.0, mockProcessor.getLastAmount()); // Last amount
        assertEquals(2, mockProcessor.getCallCount()); // Called twice
    }

    @Test
    void real_processors_have_correct_types() {
        // Arrange
        PaymentProcessor creditCard = new CreditCardProcessor("1234567890123456");
        PaymentProcessor paypal = new PayPalProcessor("test@example.com");
        PaymentProcessor bitcoin = new BitcoinProcessor("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa");

        // Act & Assert
        assertEquals("Credit Card", creditCard.getPaymentType());
        assertEquals("PayPal", paypal.getPaymentType());
        assertEquals("Bitcoin", bitcoin.getPaymentType());
    }

}
