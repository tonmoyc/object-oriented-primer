package com.objectprimer;

public class Line {

    private String productName;
    private int quantity;
    private double unitPrice;

    public Line(String productName, int quantity, double unitPrice) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        System.out.println("Line created: " + quantity + "x " + productName + " @ $" + unitPrice);
    }

    public double getTotal() {
        return quantity * unitPrice;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void printDetails() {
        System.out.println("  " + quantity + "x " + productName + " @ $" + unitPrice +
                " = $" + getTotal());
    }

}
