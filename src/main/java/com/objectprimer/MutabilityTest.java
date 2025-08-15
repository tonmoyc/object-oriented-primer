package com.objectprimer;

public class MutabilityTest {

    public static void main(String[] args) {

        System.out.println("=== Testing MUTABLE Object ===");
        MutableExample mutable = new MutableExample(10);
        System.out.println("Before increase: " + mutable.getSomeNumber());
        mutable.increase(); // Changes the SAME object
        System.out.println("After increase: " + mutable.getSomeNumber());

        System.out.println("\n=== Testing IMMUTABLE Object ===");
        ImmutableExample immutable1 = new ImmutableExample(10);
        System.out.println("Before increase: " + immutable1.getSomeNumber());
        ImmutableExample immutable2 = immutable1.increase(); // Returns NEW object
        System.out.println("Original object: " + immutable1.getSomeNumber());
        System.out.println("New object: " + immutable2.getSomeNumber());

        System.out.println("\n=== Verifying They're Different Objects ===");
        System.out.println("Same object? " + (immutable1 == immutable2));

    }

}
