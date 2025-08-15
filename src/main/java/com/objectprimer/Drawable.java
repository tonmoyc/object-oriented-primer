package com.objectprimer;

public interface Drawable {

    void draw(); // Interface method - no implementation

    // Java 8+ allows default methods in interfaces
    default void describe() {
        System.out.println("This is a drawable object");
    }

}
