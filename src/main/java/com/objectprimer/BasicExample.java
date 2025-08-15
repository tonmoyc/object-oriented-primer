package com.objectprimer;

public class BasicExample {

    public static void main(String[] args) {
        Foo object1 = new Foo();
        Foo object2 = new Foo();

        System.out.println("object1 == object2: " + (object1 == object2)); // should be false
        System.out.println("object1.equals(object2): " + object1.equals(object2)); // should be false

        System.out.println("Successfully created two different Foo instances!");

    }

}
