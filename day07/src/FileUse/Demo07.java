package FileUse;

import org.w3c.dom.ls.LSOutput;

import java.io.File;
import java.io.IOException;

public class Demo07 {
    public static void main(String[] args) throws IOException {
    File f3=new File("D:\\FileStudy\\a.txt");
    boolean b1=f3.createNewFile();
    System.out.println(b1);

    File f2=new File("D:\\FileStudy\\study");
    boolean b2=f2.mkdir();
    System.out.println("创建文件夹是否成功"+b2);

    File f1=new File("D:\\FileStudy\\study");
    boolean b3=f2.mkdir();
    System.out.println("创建文件夹是否成功"+b3);
    }
}