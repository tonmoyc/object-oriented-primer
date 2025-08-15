package com.objectprimer;

public class BehaviorExample {

    private int number;
    private String name;

    public BehaviorExample(int initialNumber, String initialName) {
        this.number = initialNumber;
        this.name = initialName;
    }

    // Method that returns something
    public int getDoubledNumber() {
        return this.number * 2;
    }

    // Method that returns nothing (void)
    public void printInfo() {
        System.out.println("Object info - Number: " + number + ", Name: " + name);
    }

    // Method that takes parameter and changes state
    public void setNumber(int newNumber) {
        System.out.println("Changing number from " + this.number + " to " + newNumber);
        this.number = newNumber;
    }

    // Method that takes parameter and returns calculated result
    public int multiply(int other) {
        int result = this.number * other;
        System.out.println(this.number + " * " + other + " = " + result);
        return result;
    }

    // Method that takes another object as parameter
    public void compareWith(BehaviorExample other) {
        System.out.println("My number: " + this.number + ", Other's number: " + other.number);
        if (this.number > other.number) {
            System.out.println("I have the bigger number!");
        } else if (this.number < other.number) {
            System.out.println("Other has the bigger number!");
        } else {
            System.out.println("We have the same number!");
        }
    }

    // Private method used internally
    private boolean isEven() {
        return this.number % 2 == 0;
    }

    // Public method that uses private method
    public void checkIfEven() {
        if (isEven()) {
            System.out.println(this.number + " is even");
        } else {
            System.out.println(this.number + " is odd");
        }
    }



}
