package com.lab.conflict;
@SuppressWarnings({"squid:S106", "java:S1104"})

public interface InterfaceB {
    default void hello() {
        System.out.println("Hello from Interface B");
    }
    void rest();
}
