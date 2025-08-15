package com.objectprimer;

public class DependencyExample {

    private Logger logger; // For dependency injection

    // Constructor for dependency injection
    public DependencyExample(Logger logger) {
        this.logger = logger;
        System.out.println("DependencyExample created with injected logger");
    }

    // Method 1: Instantiate dependency directly
    public void methodWithDirectInstantiation() {
        Logger logger = new Logger("DirectLogger");
        logger.debug("Created logger inside method");
    }

    // Method 2: Use service locator
    public void methodWithServiceLocator() {
        Logger logger = ServiceLocator.getLogger();
        logger.debug("Got logger from service locator");
    }

    // Method 3: Use injected dependency
    public void methodWithInjectedDependency() {
        this.logger.debug("Using injected logger dependency");
    }

}
