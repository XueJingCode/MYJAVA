package ThrowsUse;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class Demo02 {
    public static void main(String[] args) {
        try{
            process1("hello","gbk");
        }catch(UnsupportedEncodingException e){
            e.printStackTrace();
        }catch(NullPointerException e){
            e.printStackTrace();
        }
    }

    public static void process1(String str,String charset) throws UnsupportedEncodingException, NullPointerException{
        if(str == null ||charset == null){
            throw new NullPointerException();
        }
        if(!"gbk".equalsIgnoreCase(charset)){
            throw new UnsupportedEncodingException();
        }

        byte[] bytes = str.getBytes("gbk");
        System.out.println(Arrays.toString(bytes));
    }

}
