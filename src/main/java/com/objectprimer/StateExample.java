package com.objectprimer;

public class StateExample {

    // Private properties (state)
    private int someNumber;
    private String someString;

    // Constant
    private static final int CONSTANT_NUMBER = 42;

    // Constructor with parameters
    public StateExample(int initialNumber, String initialString) {
        this.someNumber = initialNumber;
        this.someString = initialString;
        System.out.println("StateExample created with number: " + initialNumber + ", string: " + initialString);
    }

    // Public methods to access private state
    public int getSomeNumber() {
        return this.someNumber;
    }

    public String getSomeString() {
        return this.someString;
    }

    public void setSomeNumber(int newNumber) {
        this.someNumber = newNumber;
    }

    // Method to access constant
    public static int getConstantNumber() {
        return CONSTANT_NUMBER;
    }

    // Method to demonstrate accessing another instance's private property
    public int getSomeNumberFrom(StateExample other) {
        return other.someNumber; // This works because they're same class!
    }

}
