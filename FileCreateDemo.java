import java.io.File;
import java.io.IOException;

public class FileCreateDemo {
    public static void main(String[] args) throws IOException {
        // 1. 创建目录
        File dir = new File("myFolder/subFolder");
        if (!dir.exists()) {
            boolean ok = dir.mkdirs();
            System.out.println("目录创建结果: " + ok);
        }

        // 2. 创建文件
        File file = new File("myFolder/subFolder/note.txt");
        if (!file.exists()) {
            boolean ok = file.createNewFile();
            System.out.println("文件创建结果: " + ok);
        }

        // 3. 删除文件（已注释）
        // boolean deleted = file.delete();
        // System.out.println("删除结果: " + deleted);
    }
}

