package homeworkjava;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Student {
    private String id;
    private String name;
    private double chinese;
    private double math;
    private double english;

    
    public Student(String id, String name, double chinese, double math, double english) {
        this.id = id;
        this.name = name;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    
    public double getSum() {
        return chinese + math + english;
    }

    
    public double getAvg() {
        return getSum() / 3.0;
    }

    
    public void showInfo() {
        System.out.printf("学号：%s，姓名：%s，语文：%.1f，数学：%.1f，英语：%.1f",
                id, name, chinese, math, english);
    }
}


public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("请输入要录入的学生人数：");
        int count = scanner.nextInt();
        scanner.nextLine(); 

        
        for (int i = 0; i < count; i++) {
            System.out.println("\n------ 录入第 " + (i + 1) + " 位学生信息 ------");
            System.out.print("学号：");
            String id = scanner.next();
            System.out.print("姓名：");
            String name = scanner.next();
            System.out.print("语文成绩：");
            double chinese = scanner.nextDouble();
            System.out.print("数学成绩：");
            double math = scanner.nextDouble();
            System.out.print("英语成绩：");
            double english = scanner.nextDouble();

            Student student = new Student(id, name, chinese, math, english);
            students.add(student);
        }

        
        System.out.println("\n================ 学生成绩列表 ================");
        for (Student s : students) {
            s.showInfo();  

            double sum = s.getSum();
            double avg = s.getAvg();

            
            String level;
            if (avg >= 90) {
                level = "优秀";
            } else if (avg >= 70) {
                level = "良好";
            } else if (avg >= 60) {
                level = "及格";
            } else {
                level = "不及格";
            }

            System.out.printf("，总分：%.2f，平均分：%.2f，等级：%s\n", sum, avg, level);
        }

        scanner.close();
    }
}