package com.objectprimer;

public class MutableExample {

    private int someNumber;

    public MutableExample(int initialNumber) {
        this.someNumber = initialNumber;
        System.out.println("Mutable created with: " + initialNumber);
    }

    // This method CHANGES the object's state
    public void increase() {
        this.someNumber = this.someNumber + 1;
        System.out.println("Increased to: " + this.someNumber);
    }

    public int getSomeNumber() {
        return this.someNumber;
    }

}
