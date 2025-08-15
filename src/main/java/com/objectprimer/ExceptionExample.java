package com.objectprimer;

public class ExceptionExample {

    private int value;

    public ExceptionExample(int startWith) {
        if (startWith < 0) {
            throw new IllegalArgumentException("A negative starting number is not allowed");
        }
        this.value = startWith;
        System.out.println("ExceptionExample created with value: " + startWith);
    }

    public int getValue() {
        return value;
    }

    // Method that can throw custom exception
    public void processValue() {
        if (value == 0) {
            throw new CanNotFindFoo("Cannot process when value is zero");
        }

        if (value < 5) {
            throw new CanNotFindFoo("Value " + value + " is too small to process");
        }

        System.out.println("Successfully processed value: " + value);
    }

    // Method that demonstrates early return vs exception
    public boolean tryProcess() {
        if (value < 5) {
            System.out.println("Value too small, returning false instead of throwing");
            return false; // Early return instead of exception
        }

        System.out.println("Processing succeeded, returning true");
        return true;
    }

    // Method with multiple exception scenarios
    public void riskyOperation() {
        if (value == 13) {
            throw new RuntimeException("Unlucky number!");
        }

        if (value > 100) {
            throw new IllegalStateException("Value too large: " + value);
        }

        System.out.println("Risky operation completed safely with value: " + value);
    }

}
