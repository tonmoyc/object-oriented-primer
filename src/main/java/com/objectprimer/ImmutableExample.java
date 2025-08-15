package com.objectprimer;

public class ImmutableExample {

    private final int someNumber; // final = can't be changed

    public ImmutableExample(int initialNumber) {
        this.someNumber = initialNumber;
        System.out.println("Immutable created with: " + initialNumber);
    }

    // This method RETURNS a NEW object instead of changing this one
    public ImmutableExample increase() {
        System.out.println("Creating new immutable with increased value");
        return new ImmutableExample(someNumber + 1);
    }

    public int getSomeNumber() {
        return this.someNumber;
    }

}
