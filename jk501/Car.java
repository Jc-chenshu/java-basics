package jk501;

@SuppressWarnings({"squid:S106", "java:S1104"})
public class Car {
    // 1. 定义成员变量gas
    private float gas;

    // 2. 构造方法：初始化gas的值
    public Car() {
        this.gas = 50.0f; // 给一个默认值，比如初始油量50升
    }

    // 3. 正确的getGas方法
    public float getGas() {
        return gas;
    }

    // 4. main方法：程序入口，执行语句要写在这里
    public static void main(String[] args) {
        // 创建对象和打印输出，必须放在main方法里
        Car car = new Car();
        System.out.println(car.getGas());
    }
}
