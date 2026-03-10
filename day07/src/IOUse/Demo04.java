package IOUse;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class Demo04 {
    public static void main(String[] args) throws IOException {
        Reader r1=new FileReader("D:\\FileStudy\\words.txt");
        System.out.println();

        char[] arr=new char[5];
        int len;
        while((len=r1.read(arr))!=-1){
            System.out.println(new String(arr,0,len));
        }

        r1.close();
    }
}
