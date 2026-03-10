package FileUse;

import java.io.File;
import java.io.IOException;

public class Demo04 {
    public static void main(String[] args) throws IOException {
        File f1=new File("D:\\FileStudy");
        System.out.println("文件"+f1.getName()+" 是否存在"+f1.exists()+" 是文件夹"+
                f1.isDirectory()+" 是文件"+f1.isFile());
    }
}
