package com.objectprimer;

public class BehaviorTest {

    public static void main(String[] args) {

        System.out.println("=== Creating Objects ===");
        BehaviorExample obj1 = new BehaviorExample(15, "First");
        BehaviorExample obj2 = new BehaviorExample(20, "Second");

        System.out.println("\n=== Testing Return Values ===");
        int doubled = obj1.getDoubledNumber();
        System.out.println("Doubled value: " + doubled);

        System.out.println("\n=== Testing Void Methods ===");
        obj1.printInfo();

        System.out.println("\n=== Testing Parameter Methods ===");
        obj1.setNumber(25);
        int result = obj1.multiply(3);

        System.out.println("\n=== Testing Object Parameters ===");
        obj1.compareWith(obj2);

        System.out.println("\n=== Testing Private Method Usage ===");
        obj1.checkIfEven();
        obj2.checkIfEven();

    }

}
