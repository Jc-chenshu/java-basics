package com.lab.phone;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class PhoneTest {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone("华为");
        
        phone.play();
        phone.play();
        phone.play();
        phone.play();
        phone.play();
        phone.play();
        phone.play();
        
        phone.charge();
        System.out.println("当前电量:" + phone.getBatteryLevel() + "%");
        phone.pause();
    }
}
