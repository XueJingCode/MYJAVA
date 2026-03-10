package IOUse;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class Demo02 {
    public static void main(String[] args) throws IOException {
        OutputStream os=new FileOutputStream(("D:\\FileStudy\\b.txt"),true);

        String lineSeparator=System.lineSeparator();
        os.write(lineSeparator.getBytes());

        os.write(99);
        os.write(98);
        os.write(97);
        os.write('a');

        byte[] arr1 = "hello".getBytes();
        os.write(arr1);

        byte[] arr2 = "worldabdd".getBytes();
        os.write(arr2,0,5);
        System.out.println("写出结束");
    }
}
