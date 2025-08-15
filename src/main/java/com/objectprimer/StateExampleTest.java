package com.objectprimer;

public class StateExampleTest {

    public static void main(String[] args) {

        System.out.println("=== Testing Constructor Parameters ===");
        StateExample object1 = new StateExample(10, "Hello");
        StateExample object2 = new StateExample(20, "World");

        System.out.println("\n=== Testing Property Access ===");
        System.out.println("object1 number: " + object1.getSomeNumber());
        System.out.println("object1 string: " + object1.getSomeString());

        System.out.println("\n=== Testing State Modification ===");
        object1.setSomeNumber(15);
        System.out.println("object1 number after change: " + object1.getSomeNumber());

        System.out.println("\n=== Testing Constant Access ===");
        System.out.println("Constant value: " + StateExample.getConstantNumber());

        System.out.println("\n=== Testing Cross-Instance Property Access ===");
        System.out.println("object2's number accessed from object1: " + object1.getSomeNumberFrom(object2));

    }

}
