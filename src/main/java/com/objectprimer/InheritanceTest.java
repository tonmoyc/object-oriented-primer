package com.objectprimer;

public class InheritanceTest {

    public static void main(String[] args) {

        System.out.println("=== Creating Objects ===");
        Rectangle rectangle = new Rectangle("red", 5.0, 3.0);
        Circle circle = new Circle("blue", 4.0);

        System.out.println("\n=== Testing Abstract Class Methods ===");
        rectangle.getArea();
        circle.getArea();

        System.out.println("\n=== Testing Interface Methods ===");
        rectangle.draw();
        circle.draw();
        rectangle.describe(); // Default interface method

        System.out.println("\n=== Testing Inheritance ===");
        rectangle.printColor(); // Overridden method
        circle.printColor();    // Inherited method

        System.out.println("\n=== Testing Protected Access ===");
        rectangle.useInternalMethod();

        System.out.println("\n=== Polymorphism with Interface ===");
        Drawable[] drawables = {rectangle, circle};
        for (Drawable drawable : drawables) {
            drawable.draw(); // Same method call, different behavior
        }

    }

}
