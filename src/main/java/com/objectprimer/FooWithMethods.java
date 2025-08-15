package com.objectprimer;

public class FooWithMethods {

    // Constructor
    public FooWithMethods() {
        System.out.println("FooWithMethods instance created!");
    }

    // Instance method (object method)
    public void someMethod() {
        System.out.println("Instance method called on " + this);
    }

    // Static method
    public static void aStaticMethod() {
        System.out.println("Static method called - no instance needed!");
    }

    // Static factory method
    public static FooWithMethods create() {
        System.out.println("Creating FooWithMethods via static factory method");
        return new FooWithMethods();
    }
}