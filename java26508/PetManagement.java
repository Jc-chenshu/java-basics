
package java26508;   
@SuppressWarnings({"squid:S106", "java:S1104"})

abstract class Pet {
    private String name;
    private int age;
    private String healthStatus;

    protected Pet(String name, int age, String healthStatus) {
        this.name = name;
        this.age = age;
        this.healthStatus = healthStatus;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }

    public abstract void makeSound();
    public abstract void showTalent();

    public void displayInfo() {
        System.out.println("姓名：" + name + "，年龄：" + age + "，健康状态：" + healthStatus);
    }
}

class Dog extends Pet {
    public Dog(String name, int age, String healthStatus) {
        super(name, age, healthStatus);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " 汪汪叫！");
    }

    @Override
    public void showTalent() {
        System.out.println(getName() + " 会看家！");
    }
}

class Cat extends Pet {
    public Cat(String name, int age, String healthStatus) {
        super(name, age, healthStatus);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " 喵喵叫！");
    }

    @Override
    public void showTalent() {
        System.out.println(getName() + " 会抓老鼠！");
    }
}

public class PetManagement {
    public static void main(String[] args) {
        Pet[] pets = new Pet[3];
        pets[0] = new Dog("旺财", 3, "健康");
        pets[1] = new Cat("咪咪", 2, "良好");
        pets[2] = new Dog("大黄", 5, "需体检");

        for (Pet p : pets) {
            p.displayInfo();
            p.makeSound();
            p.showTalent();
            System.out.println("--------------------");
        }
    }
}