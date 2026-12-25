package com.lab.conflict;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class MyClass implements InterfaceA, InterfaceB {
    @Override
    public void hello() {
        InterfaceA.super.hello();
    }

    @Override
    public void work() {
        System.out.println("MyClass 正在工作");
    }

    @Override
    public void rest() {
        System.out.println("MyClass 正在休息");
    }
}
