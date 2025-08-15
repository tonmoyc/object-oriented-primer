package com.objectprimer;

// service locator pattern
public class ServiceLocator {

    private static Logger logger = new Logger("GlobalLogger");

    public static Logger getLogger() {
        System.out.println("ServiceLocator: Providing logger instance");
        return logger;
    }

}
