package FileUse;

import java.io.File;
import java.sql.Date;


public class Demo05 {
    public static void main(String[] args) {
        showFileTree(new File("D:\\FileStudy"));
    }

    private static void showFileTree(File f1) {
        File[] files=f1.listFiles();
        for(File f:files) {
            if(f.isDirectory()) {
                System.out.println("目录为"+f.getName());
                showFileTree(f);
            }
            else {
                System.out.println("文件为"+f.getName()+"最后一次修改为"+new Date(f1.lastModified()));

            }
        }

    }
}
