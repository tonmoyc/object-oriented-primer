package com.objectprimer;

public class Rectangle extends Shape implements Drawable {

    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(color); // Call parent constructor
        this.width = width;
        this.height = height;
        System.out.println("Rectangle created: " + width + "x" + height);
    }

    // Implement abstract method from Shape
    @Override
    public double getArea() {
        double area = width * height;
        System.out.println("Calculating rectangle area: " + area);
        return area;
    }

    // Implement interface method from Drawable
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle " + width + "x" + height);
    }

    // Access protected method from parent
    public void useInternalMethod() {
        internalMethod(); // This works because it's protected
    }

    // Override parent method
    @Override
    public void printColor() {
        System.out.println("This rectangle is beautifully " + color);
    }

}
