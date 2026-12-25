package java26420;


public class J26420 {
    public static void main(String[] args) {
        // 使用无参构造创建圣采儿
        ShengCaierRole caiEr1 = new ShengCaierRole();
        caiEr1.showInfo();      // 显示姓名、年龄（来自父类）
        caiEr1.action();        // 调用父类的“普通角色活动”
        caiEr1.investigate();   // 调查线索（新方法）
        caiEr1.reasoning();     // 推理（新方法）

        System.out.println("----------------");

        // 使用有参构造创建圣采儿（自定义信息）
        ShengCaierRole caiEr2 = new ShengCaierRole("圣采儿", 20, "轮回灵炉");
        caiEr2.showInfo();
        caiEr2.action();
        caiEr2.investigate();
        caiEr2.reasoning();
    }
}
@SuppressWarnings({"squid:S106", "java:S1104","java:S1104"})

// 角色类（完全按照图片中的定义）
class Role {
    public String name;
    public int age;

    public Role(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void showInfo() {
        System.out.println("角色姓名：" + name + "，年龄：" + age);
    }

    public void action() {
        System.out.println("普通角色进行日常活动");
    }
}

// 圣采儿类，继承Role
class ShengCaierRole extends Role {
    public String skill;   // 新增属性：技能

    // 无参构造：给默认值
    public ShengCaierRole() {
        super("圣采儿", 18);   // 调用父类构造，设置默认姓名和年龄
        this.skill = "轮回之刃";
    }

    // 有参构造：完全自定义
    public ShengCaierRole(String name, int age, String skill) {
        super(name, age);     // 调用父类构造
        this.skill = skill;
    }
@SuppressWarnings({"squid:S106", "java:S1104"})

    // 新增方法：调查线索
    public void investigate() {
        System.out.println(name + " 正在调查魔族线索，技能[" + skill + "]发挥了作用。");
    }
@SuppressWarnings({"squid:S106", "java:S1104"})

    // 新增方法：推理
    public void reasoning() {
        System.out.println(name + " 进行推理，发现了敌人的弱点！");
    }
}