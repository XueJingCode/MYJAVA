package FileUse;

import java.io.File;
import java.util.Date;

public class Demo02 {
    public static void main(String[] args) {
        File f1=new File("D:\\FileStudy");
        String[] names=f1.list();
        for(String s:names){
            System.out.println(s);
        }
        System.out.println("---------");
        File[] files=f1.listFiles();
        for(File file:files){
            System.out.println("文件名为"+file.getName()+"最后一次修改时间"+new Date(file.lastModified()));
        }
    }
}
