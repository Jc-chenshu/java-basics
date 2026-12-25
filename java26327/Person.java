package java26327;
@SuppressWarnings({"squid:S106", "java:S1104","java:S101"})
        public class Person {
    public int age;

    public int gender;
    public String name;

    public Person(int age1, int gender1, String name1) {
        
        age = age1;
        gender = gender1;
        name = name1;
    }

    public String test() {
        return "我学会了";
    }


    public static void main(String[] args) {
        Person hrc;
        hrc = new Person(18, 0, "张三");
        System.out.println(hrc.name + ":" + hrc.age + ":" + (hrc.gender == 0 ? "男生": "女生")) ;
        System.out.println(hrc.test());
    }


    }

