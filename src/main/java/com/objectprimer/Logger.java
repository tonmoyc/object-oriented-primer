package com.objectprimer;

public class Logger {

    private String name;

    public Logger(String name) {
        this.name = name;
        System.out.println("Logger '" + name + "' created");
    }

    public void debug(String message) {
        System.out.println("[DEBUG-" + name + "] " + message);
    }

    public void info(String message) {
        System.out.println("[INFO-" + name + "] " + message);
    }

}
