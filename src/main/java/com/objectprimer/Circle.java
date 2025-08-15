package com.objectprimer;

public class Circle extends Shape implements Drawable {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
        System.out.println("Circle created with radius: " + radius);
    }

    @Override
    public double getArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Calculating circle area: " + area);
        return area;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }

}
