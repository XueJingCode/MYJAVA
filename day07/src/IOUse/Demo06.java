package IOUse;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class Demo06 {
    public static void main(String[] args) throws IOException {
        Writer w1=new FileWriter("c.txt");
        String lineString=System.lineSeparator();
        w1.write('a');
        w1.write('我');
        w1.write('~');
        w1.write(lineString);

        char[] arr="我本将心照明月".toCharArray();
        w1.write(arr);
        w1.write(arr,1,3);
        w1.write(lineString);

        w1.write("奈何明月照沟渠");
        w1.write("我就是中国人",3,3);
        w1.write(lineString);

        w1.flush();
        w1.close();
        System.out.println("写入成功");
    }
}
