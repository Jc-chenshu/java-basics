import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class J26608 {
    public static void main(String[] args) {
        String[] students = {"小红", "张伟", "小蓝", "陈浩", "小紫"};
        String filePath = "io_lab/students.txt";
        File dir = new File("io_lab");
        if (!dir.exists()) {
            dir.mkdirs(); 
            System.out.println("✅ 已自动创建 io_lab 文件夹");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String name : students) {
                bw.write(name);      
                bw.newLine();        
            }
            System.out.println("✅ 学生名单已成功写入文件！");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
