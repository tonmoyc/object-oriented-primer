package com.objectprimer;

import java.util.Arrays;
import java.util.List;

public class CompositionTest {

    public static void main(String[] args) {

        System.out.println("=== Creating Components ===");

        // Create individual line items
        Line line1 = new Line("Laptop", 1, 999.99);
        Line line2 = new Line("Mouse", 2, 25.50);
        Line line3 = new Line("Keyboard", 1, 89.99);

        // Create payment processor
        PaymentProcessor processor = new CreditCardProcessor("4532123456789012");

        System.out.println("\n=== Composition Method 1: Adding Lines One by One ===");
        Order order1 = new Order("John Doe", 1001, processor);
        order1.addLine(line1);
        order1.addLine(line2);
        order1.addLine(line3);

        order1.printOrderSummary();

        System.out.println("\n=== Composition Method 2: Providing Collection ===");
        List<Line> predefinedLines = Arrays.asList(
                new Line("Monitor", 2, 299.99),
                new Line("USB Cable", 3, 12.99),
                new Line("Webcam", 1, 79.99)
        );

        PaymentProcessor paypalProcessor = new PayPalProcessor("jane@example.com");
        Order order2 = new Order("Jane Smith", 1002, paypalProcessor, predefinedLines);

        order2.printOrderSummary();

        System.out.println("\n=== Testing Composed Behavior ===");
        System.out.println("Order 1 has " + order1.getLineCount() + " lines");
        System.out.println("Order 2 has " + order2.getLineCount() + " lines");

        // The order delegates payment processing to its composed payment processor
        order1.processPayment();
        order2.processPayment();

        System.out.println("\n=== Demonstrating Different Composition ===");
        // Same order structure, different payment behavior through composition
        Order order3 = new Order("Bob Wilson", 1003,
                new BitcoinProcessor("bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh"),
                predefinedLines);
        order3.processPayment(); // Same order data, different payment behavior!

    }

}
