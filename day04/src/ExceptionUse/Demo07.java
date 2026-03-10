package ExceptionUse;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class Demo07 {

    public static void main(String[] args) {
        try {
            process1("我本将心向明月", "UTF-8");
            process2("D:\\Java\\my projects\\day04\\src\\ExceptionUse\\a.txt");

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            System.out.println("方法1错误了！");
        } catch (IOException e) {  // 捕获IOException处理process2可能的异常
            e.printStackTrace();
            System.out.println("方法2错误了！");
        }
    }

    public static void process1(String str, String charset) throws UnsupportedEncodingException {
        byte[] arr = str.getBytes(charset);
        System.out.println(Arrays.toString(arr));
    }

    public static void process2(String str) throws IOException {
        Files.write(Paths.get(str), "我本将心向明月".getBytes());
        System.out.println("写入成功！");
    }
}
