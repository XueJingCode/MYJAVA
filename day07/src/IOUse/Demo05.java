package IOUse;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo05 {
    public static void main(String[] args) {
        try(BufferedReader r1=new BufferedReader(new FileReader("D:\\FileStudy\\words.txt"))){
            String str;
            while((str=r1.readLine())!=null){
                System.out.println(str);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
