package java26424;

@SuppressWarnings({"squid:S106", "java:S1104"})
// 注意：Person 类去掉 public 修饰
abstract class Person {
    private String name;
    private String id;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract void work();

    public void showInfo() {
        System.out.println("姓名：" + name + "，编号：" + id);
    }

    // getter/setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}

class Student extends Person {
    public Student(String name, String id) {
        super(name, id);
    }

    @Override
    public void work() {
        System.out.println("正在学习...");
    }
}

// 只有这个 Test 是 public，且包含 main 方法
public class Test {
    public static void main(String[] args) {
        Student stu = new Student("张三", "202500001");
        stu.showInfo();
        stu.work();
    }
}
