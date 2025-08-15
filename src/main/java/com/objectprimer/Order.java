package com.objectprimer;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<Line> lines;
    private PaymentProcessor paymentProcessor; // Composition with service object
    private String customerName;
    private int orderNumber;

    public Order(String customerName, int orderNumber, PaymentProcessor paymentProcessor) {
        this.customerName = customerName;
        this.orderNumber = orderNumber;
        this.paymentProcessor = paymentProcessor; // Injected dependency
        this.lines = new ArrayList<>();
        System.out.println("Order #" + orderNumber + " created for " + customerName +
                " with " + paymentProcessor.getPaymentType() + " payment");
    }

    // Constructor that accepts a collection of lines
    public Order(String customerName, int orderNumber, PaymentProcessor paymentProcessor,
                 List<Line> lines) {
        this(customerName, orderNumber, paymentProcessor);
        this.lines = new ArrayList<>(lines); // Copy the provided lines
        System.out.println("Order initialized with " + lines.size() + " existing lines");
    }

    public void addLine(Line line) {
        lines.add(line);
        System.out.println("Added line to order: " + line.getProductName());
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Line line : lines) {
            total += line.getTotal();
        }
        return total;
    }

    public void printOrderSummary() {
        System.out.println("\n=== ORDER SUMMARY ===");
        System.out.println("Order #" + orderNumber + " for " + customerName);
        System.out.println("Payment method: " + paymentProcessor.getPaymentType());
        System.out.println("Items:");

        for (Line line : lines) {
            line.printDetails();
        }

        System.out.println("TOTAL: $" + calculateTotal());
    }

    public void processPayment() {
        double total = calculateTotal();
        System.out.println("\nProcessing payment for order #" + orderNumber);
        paymentProcessor.processPayment(total); // Delegates to composed object
    }

    public List<Line> getLines() {
        return new ArrayList<>(lines); // Return copy to prevent external modification
    }

    public int getLineCount() {
        return lines.size();
    }

}
