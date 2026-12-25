package FileLabProject.src;
import java.io.File;
import java.io.IOException;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class IoLabTask {
    public static void main(String[] args) {
        // 1. 创建io_lab目录对象（项目根目录下）
        File ioLabDir = new File("io_lab");

        // 2. 检查并创建目录
        if (!ioLabDir.exists()) {
            boolean dirCreated = ioLabDir.mkdirs();
            if (dirCreated) {
                System.out.println("✅ io_lab目录创建成功");
            } else {
                System.out.println("❌ io_lab目录创建失败");
                return;
            }
        } else {
            System.out.println("ℹ io_lab目录已存在");
        }

        // 3. 创建source.txt文件
        File sourceFile = new File(ioLabDir, "source.txt");
        try {
            if (!sourceFile.exists()) {
                boolean fileCreated = sourceFile.createNewFile();
                if (fileCreated) {
                    System.out.println("✅ source.txt文件创建成功");
                } else {
                    System.out.println("ℹ source.txt文件已存在");
                }
            }
        } catch (IOException e) {
            System.out.println("❌ source.txt文件创建失败：" + e.getMessage());
            e.printStackTrace();
        }

        // 4. 创建newFile.txt文件
        File newFile = new File(ioLabDir, "newFile.txt");
        try {
            if (!newFile.exists()) {
                boolean fileCreated = newFile.createNewFile();
                if (fileCreated) {
                    System.out.println("✅ newFile.txt文件创建成功");
                } else {
                    System.out.println("ℹ newFile.txt文件已存在");
                }
            }
        } catch (IOException e) {
            System.out.println("❌ newFile.txt文件创建失败：" + e.getMessage());
            e.printStackTrace();
        }

        // 5. 打印source.txt的绝对路径和文件大小
        if (sourceFile.exists() && sourceFile.isFile()) {
            System.out.println("\n📄 source.txt文件信息：");
            System.out.println("绝对路径：" + sourceFile.getAbsolutePath());
            System.out.println("文件大小：" + sourceFile.length() + " 字节");
        } else {
            System.out.println("❌ source.txt文件不存在或不是文件，无法获取信息");
        }

        // 6. 列出io_lab目录下的所有文件
        System.out.println("\n📂 io_lab目录内容：");
        if (ioLabDir.exists() && ioLabDir.isDirectory()) {
            String[] fileNames = ioLabDir.list();
            if (fileNames != null && fileNames.length > 0) {
                for (String fileName : fileNames) {
                    System.out.println("  - " + fileName);
                }
            } else {
                System.out.println("  io_lab目录为空或无法读取内容");
            }
        } else {
            System.out.println("❌ io_lab目录不存在或不是目录");
        }
    }
}
