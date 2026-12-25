package java26061;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class J26061 {
    public static void main(String[] args) {
        File sourceFile = new File("java26061/file.txt");
        File targetFile = new File("java26061/output.txt");
        // 自动创建文件夹
        if (!sourceFile.getParentFile().exists()){
            sourceFile.getParentFile().mkdirs();
        }

        String content = "202500001 张三";
        // 固定编码
        final String CHARSET = "UTF-8";

        try (FileOutputStream fos = new FileOutputStream(sourceFile)) {
            // 指定UTF-8编码转字节，解决乱码
            fos.write(content.getBytes(CHARSET));
            System.out.println("Successfully wrote content to file.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (
            FileInputStream fis = new FileInputStream(sourceFile);
            FileOutputStream fos = new FileOutputStream(targetFile)
        ) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
            System.out.println("Successfully copied content to output.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
