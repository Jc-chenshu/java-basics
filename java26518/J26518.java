package java26518;

// 1. 先定义Car类
class Car {
    // 定义成员变量gas
    private float gas;

    // 构造方法，初始化gas
    public Car() {
        this.gas = 50.0f; // 给个默认值，比如50升油
    }

    // 你写的getGas方法，现在可以正确返回gas
    public float getGas() {
        return gas;
    }
}
@SuppressWarnings({"squid:S106", "java:S1104"})
public class J26518 {
    // 2. 主方法必须是程序入口，代码要写在方法里
    public static void main(String[] args) {
        // 3. 创建Car对象，调用方法要在方法里
        Car car = new Car();
        System.out.println(car.getGas());
    }
}
