package com.objectprimer;

public class CollectionsTest {

    public static void main(String[] args) {

        CollectionsExample.demonstrateLists();
        CollectionsExample.demonstrateMaps();
        CollectionsExample.demonstrateBusinessLogicWithCollections();

        System.out.println("\n=== COLLECTIONS IN OUR OBJECT MODEL ===");

        // Using collections in our existing classes
        Order order = new Order("Demo Customer", 9999, new CreditCardProcessor("1234567890123456"));

        // Adding lines using collections concepts
        String[] products = {"Laptop", "Mouse", "Keyboard"};
        double[] prices = {999.99, 25.50, 89.99};
        int[] quantities = {1, 2, 1};

        for (int i = 0; i < products.length; i++) {
            Line line = new Line(products[i], quantities[i], prices[i]);
            order.addLine(line);
        }

        order.printOrderSummary();

        System.out.println("\nOrder contains " + order.getLineCount() + " line items");
        System.out.println("Lines are stored in a dynamic array (List<Line>)");

    }

}
