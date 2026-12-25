package java26065;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;

public class J26065 {
    public static void main(String[] args) {
        File sourceFile = new File("java26065/file.txt");
        File targetFile = new File("java26065/output.txt");
        // 自动创建文件夹
        if (!sourceFile.getParentFile().exists()) {
            sourceFile.getParentFile().mkdirs();
        }
        String content = "202500001 张三";
        final String CODE = "UTF-8";

        // 字符输出流（指定UTF8编码写入）
        try (OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(sourceFile), CODE)) {
            osw.write(content);
            System.out.println("写入成功");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 字符输入流读取 + 字符输出流复制
        try (InputStreamReader isr = new InputStreamReader(new FileInputStream(sourceFile), CODE);
             OutputStreamWriter oswOut = new OutputStreamWriter(new FileOutputStream(targetFile), CODE)) {
            char[] buf = new char[128];
            int len;
            while ((len = isr.read(buf)) != -1) {
                oswOut.write(buf,0,len);
            }
            System.out.println("复制完成");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
