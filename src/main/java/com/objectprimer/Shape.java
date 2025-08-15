package com.objectprimer;

public abstract class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
        System.out.println("Shape created with color: " + color);
    }

    // Abstract method - must be implemented by subclasses
    public abstract double getArea();

    // Concrete method - can be used by subclasses
    public void printColor() {
        System.out.println("This shape is " + color);
    }

    // Protected method - accessible to subclasses
    protected void internalMethod() {
        System.out.println("Internal shape method called");
    }

}
