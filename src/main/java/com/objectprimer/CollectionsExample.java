package com.objectprimer;

import java.util.*;

public class CollectionsExample {

        public static void demonstrateLists() {
            System.out.println("=== LISTS (Dynamic Arrays as Lists) ===");

            // Empty list
            List<String> emptyList = new ArrayList<>();
            System.out.println("Empty list size: " + emptyList.size());

            // List of strings
            List<String> listOfStrings = Arrays.asList("foo", "bar", "baz");
            System.out.println("List of strings: " + listOfStrings);

            // Looping over a list with indices
            System.out.println("\nLooping with indices:");
            for (int i = 0; i < listOfStrings.size(); i++) {
                System.out.println("  Index " + i + ": " + listOfStrings.get(i));
            }

            // Enhanced for loop
            System.out.println("\nEnhanced for loop:");
            for (String value : listOfStrings) {
                System.out.println("  Value: " + value);
            }

            // Adding items to a mutable list
            List<String> mutableList = new ArrayList<>(listOfStrings);
            mutableList.add("qux");
            System.out.println("\nAfter adding 'qux': " + mutableList);

            // Retrieving specific values
            System.out.println("\nSpecific retrievals:");
            System.out.println("  First item: " + mutableList.get(0));
            System.out.println("  Last item: " + mutableList.get(mutableList.size() - 1));
        }

        public static void demonstrateMaps() {
            System.out.println("\n=== MAPS (Dynamic Arrays as Maps) ===");

            // Empty map
            Map<String, String> emptyMap = new HashMap<>();
            System.out.println("Empty map size: " + emptyMap.size());

            // Map of strings
            Map<String, String> mapOfStrings = new HashMap<>();
            mapOfStrings.put("foo", "bar");
            mapOfStrings.put("bar", "baz");
            mapOfStrings.put("hello", "world");
            System.out.println("Map of strings: " + mapOfStrings);

            // Looping over a map
            System.out.println("\nLooping over map:");
            for (Map.Entry<String, String> entry : mapOfStrings.entrySet()) {
                System.out.println("  Key: " + entry.getKey() + ", Value: " + entry.getValue());
            }

            // Alternative: looping over keys
            System.out.println("\nLooping over keys only:");
            for (String key : mapOfStrings.keySet()) {
                System.out.println("  Key: " + key + " -> Value: " + mapOfStrings.get(key));
            }

            // Retrieving specific values
            System.out.println("\nSpecific retrievals:");
            System.out.println("  Value for 'foo': " + mapOfStrings.get("foo"));
            System.out.println("  Value for 'hello': " + mapOfStrings.get("hello"));
            System.out.println("  Value for 'missing': " + mapOfStrings.get("missing"));

            // Adding items to the map
            mapOfStrings.put("new", "value");
            System.out.println("\nAfter adding 'new' -> 'value': " + mapOfStrings);

        }

    public static void demonstrateBusinessLogicWithCollections() {
        System.out.println("\n=== BUSINESS LOGIC WITH COLLECTIONS ===");

        // List of order totals
        List<Double> orderTotals = Arrays.asList(99.99, 149.99, 75.50, 299.99, 25.00);

        double sum = 0.0;
        double max = orderTotals.get(0);
        double min = orderTotals.get(0);

        for (double total : orderTotals) {
            sum += total;
            if (total > max) max = total;
            if (total < min) min = total;
        }

        System.out.println("Order analysis:");
        System.out.println("  Total orders: " + orderTotals.size());
        System.out.println("  Sum: $" + sum);
        System.out.println("  Average: $" + (sum / orderTotals.size()));
        System.out.println("  Largest order: $" + max);
        System.out.println("  Smallest order: $" + min);

        // Map for customer order counts
        Map<String, Integer> customerOrderCounts = new HashMap<>();
        customerOrderCounts.put("John Doe", 5);
        customerOrderCounts.put("Jane Smith", 3);
        customerOrderCounts.put("Bob Wilson", 8);
        customerOrderCounts.put("Alice Brown", 2);

        System.out.println("\nCustomer order analysis:");
        String bestCustomer = "";
        int maxOrders = 0;

        for (Map.Entry<String, Integer> entry : customerOrderCounts.entrySet()) {
            String customer = entry.getKey();
            int orders = entry.getValue();
            System.out.println("  " + customer + ": " + orders + " orders");

            if (orders > maxOrders) {
                maxOrders = orders;
                bestCustomer = customer;
            }
        }

        System.out.println("  Best customer: " + bestCustomer + " with " + maxOrders + " orders");
    }

}
