package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class Demo03 {
    public static void main(String[] args) {

        ArrayList<String> arraylist = new ArrayList<String>();

        arraylist.add("徐明浩");
        arraylist.add("THE8");
        arraylist.add("宝宝");
        arraylist.add("stardust");
        arraylist.add(0,"小棉花");

        List<String> list = Arrays.asList("1107","星跃夜","小好");
        arraylist.addAll(0,list);

        System.out.println(arraylist);

    }
}
