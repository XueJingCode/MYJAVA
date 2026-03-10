package FileUse;

import java.io.File;

public class Demo06 {
    public static void main(String[] args) {
        File f1=new File("D:\\FileStudy");
        boolean b1=f1.delete();
        System.out.println("删除存在的非空文件夹是否成功："+b1);

        File f2=new File("D:\\None");
        boolean b2=f1.delete();
        System.out.println("删除存在的非空文件夹是否成功："+b2);

        File f3=new File("D:\\FileStudy\\a.txt");
        boolean b3=f1.delete();
        System.out.println("删除存在的非空文件夹是否成功："+b3);
    }
}
