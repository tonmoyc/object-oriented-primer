package com.objectprimer;

public class MethodsExample {
    public static void main(String[] args) {
        System.out.println("=== Testing Constructor ===");
        FooWithMethods object1 = new FooWithMethods();

        System.out.println("\n=== Testing Instance Method ===");
        object1.someMethod();

        System.out.println("\n=== Testing Static Method ===");
        FooWithMethods.aStaticMethod();

        System.out.println("\n=== Testing Static Factory Method ===");
        FooWithMethods object2 = FooWithMethods.create();

        System.out.println("\n=== Verifying Different Instances ===");
        System.out.println("object1 == object2: " + (object1 == object2));
    }
}