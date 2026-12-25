package com.lab.conflict;
@SuppressWarnings({"squid:S106", "java:S1104"})

public interface InterfaceA {
    default void hello() {
        System.out.println("Hello from Interface A");
    }
    void work();
}