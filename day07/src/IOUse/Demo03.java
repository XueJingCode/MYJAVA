package IOUse;

import java.io.*;

public class Demo03 {
    public static void main(String[] args) {
        InputStream is=null;
        OutputStream os=null;

        try{
            is=new FileInputStream("D:\\FileStudy\\b.txt");
            os=new FileOutputStream("D:\\FileStudy\\copy.txt");

            byte[] arrs=new byte[1024];
            int len;

            while((len=is.read(arrs))!=-1){
                os.write(arrs,0,len);
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try{
                is.close();
            }catch(Exception e){
                e.printStackTrace();
            }
            try{
                os.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    System.out.println("Done");
        }

}
