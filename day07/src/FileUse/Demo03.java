package FileUse;

import java.io.File;
import java.io.IOException;

public class Demo03 {
    public static void main(String[] args) throws IOException {
        File f1=new File("..\\a.txt");

        System.out.println(f1.getAbsolutePath());
        System.out.println(f1.getPath());
        System.out.println(f1.getCanonicalPath());
        System.out.println(f1.length());
    }
}
