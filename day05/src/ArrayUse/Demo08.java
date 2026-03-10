package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo08 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.addAll(Arrays.asList("11","星","小好","11","999"));
        int count=frequency(arrayList,"11");
        System.out.println(count);
    }
    public static int frequency(List<String> list,String item){
        int count=0;
        //for each循环
        for(String str:list){
            if(str.equals(item)){
                count++;
            }
        }
        return count;
    }
}