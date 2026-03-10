package IOUse;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Demo01  {
    public static void main(String[] args)throws IOException {
        InputStream is = new FileInputStream("D:\\FileStudy\\a.txt");

        byte[] arr1 = new byte[5];
        int len;
        while( (len=is.read(arr1)) != -1) {
            System.out.println("读取到的元素个数为"+len+"读取到的元素内容为"+new String(arr1,0,len));
        }
        is.close();
    }
}
