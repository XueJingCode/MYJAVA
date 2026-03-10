package FileUse;

import java.io.File;
import java.util.Date;

public class Demo01 {
    public static void main(String[] args) {
        File f1=new File("D:\\JetBrains\\IntelliJ IDEA 2024.3.4");

        File f2=new File("D:\\JetBrains\\IntelliJ IDEA 2024.3.4\\a.txt");

        System.out.println("文件名为："+f1.getName()+"最后一次修改时间为："+new Date(f1.lastModified()));
        System.out.println("文件名为："+f1.getName()+"最后一次修改时间为："+new Date(f2.lastModified()));
    }
}
