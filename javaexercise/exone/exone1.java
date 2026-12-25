package javaexercise.exone;

public class Exone1 {
    public static void main(String[] args) {
        Max max = new Max();
        double price = max.getPrice();
        
        while (price > 0) {
            max.update(price);
            price = max.getPrice();
        }
        
        System.out.println(max.getMax());
    }
}