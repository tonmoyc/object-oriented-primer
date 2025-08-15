package com.objectprimer;

public class CanNotFindFoo extends RuntimeException {

    public CanNotFindFoo() {
        super("Could not find Foo");
    }

    public CanNotFindFoo(String message) {
        super(message);
    }

    public CanNotFindFoo(String message, Throwable cause) {
        super(message, cause);
    }

}
