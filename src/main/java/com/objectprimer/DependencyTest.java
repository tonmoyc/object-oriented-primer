package com.objectprimer;

public class DependencyTest {

    public static void main(String[] args) {

        System.out.println("=== Method 1: Direct Instantiation ===");
        DependencyExample example1 = new DependencyExample(new Logger("DummyForConstructor"));
        example1.methodWithDirectInstantiation();

        System.out.println("\n=== Method 2: Service Locator ===");
        example1.methodWithServiceLocator();

        System.out.println("\n=== Method 3: Dependency Injection ===");
        Logger injectedLogger = new Logger("InjectedLogger");
        DependencyExample example2 = new DependencyExample(injectedLogger);
        example2.methodWithInjectedDependency();

        System.out.println("\n=== Comparing Approaches ===");
        System.out.println("Direct: Creates new logger each time");
        System.out.println("Service Locator: Reuses global logger");
        System.out.println("Dependency Injection: Uses provided logger");

    }

}
