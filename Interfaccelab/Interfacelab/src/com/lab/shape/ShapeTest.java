package com.lab.shape;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class ShapeTest {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5.0, 3.0);
        Shape circle = new Circle(4.0);
        
        System.out.println("===== 图形计算结果 =====");
        System.out.println("矩形面积:" + rect.getArea());
        System.out.println("矩形周长:" + rect.getPerimeter());
        System.out.println("圆形面积:" + circle.getArea());
        System.out.println("圆形周长:" + circle.getPerimeter());
    }
}