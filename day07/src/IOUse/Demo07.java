package IOUse;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Demo07 {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw=new BufferedWriter(new FileWriter("d.txt"));

        bw.write("我本将心照明月");
        bw.newLine();
        bw.write("奈何明月照沟渠");

        bw.close();
    }
}
