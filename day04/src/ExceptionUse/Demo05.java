package ExceptionUse;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class Demo05 {
    public static void main(String[] args) {
        try{
            process1("abcd","UTF-8");
            process2("21");
        }catch (UnsupportedEncodingException e){
            e.printStackTrace();
            System.out.println("错误了！");
        }catch (NumberFormatException e){
            e.printStackTrace();
            System.out.println("错误了！");
        }
            System.out.println("end");

    }

    public static void process1(String str,String charset) throws UnsupportedEncodingException{
        byte[] arr=str.getBytes(charset);
        System.out.println(Arrays.toString(arr));
    }

    public static void process2(String str){
        int number=Integer.parseInt(str);
        System.out.println(number);
    }
}
