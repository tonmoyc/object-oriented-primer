package com.objectprimer;

public class ExceptionTest {

    public static void main(String[] args) {

        System.out.println("=== Testing Constructor Exception ===");
        try {
            ExceptionExample invalid = new ExceptionExample(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught constructor exception: " + e.getMessage());
        }

        System.out.println("\n=== Testing Custom Exception ===");
        ExceptionExample example1 = new ExceptionExample(3);
        try {
            example1.processValue();
        } catch (CanNotFindFoo e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }

        System.out.println("\n=== Testing Successful Operation ===");
        ExceptionExample example2 = new ExceptionExample(10);
        try {
            example2.processValue();
            System.out.println("No exception thrown!");
        } catch (CanNotFindFoo e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        }

        System.out.println("\n=== Testing Return vs Exception ===");
        boolean result1 = example1.tryProcess(); // Should return false
        boolean result2 = example2.tryProcess(); // Should return true
        System.out.println("Results: " + result1 + ", " + result2);

        System.out.println("\n=== Testing Multiple Exception Types ===");
        ExceptionExample[] examples = {
                new ExceptionExample(13),  // RuntimeException
                new ExceptionExample(150), // IllegalStateException
                new ExceptionExample(50)   // Should succeed
        };

        for (int i = 0; i < examples.length; i++) {
            try {
                System.out.println("Testing example " + (i + 1) + ":");
                examples[i].riskyOperation();
            } catch (RuntimeException e) {
                System.out.println("Caught: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
        }

    }

}
