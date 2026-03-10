package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;

public class Demo05 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.addAll(Arrays.asList("1107","星跃夜","小好","546","999"));
        //for循环
        for(int i=0;i<arrayList.size();i++){
            System.out.print(arrayList.get(i)+"  ");
            String item = arrayList.get(i);
            if("1107".equals(item)){
                arrayList.set(i,"LV");
            }
        }
        System.out.printf("修改后的集合为："+arrayList);

        System.out.println("-01");
        //for each循环
        for (String str : arrayList) {
            System.out.print(str+"  ");
        }

        System.out.println("-02");
        //迭代器循环
        Iterator<String> iter = arrayList.iterator();
        while(iter.hasNext()){
            String object=iter.next();
            System.out.print(object+"**");
        }
        System.out.println("-03");
        //列表迭代器循环
        ListIterator<String> iter1=arrayList.listIterator(1);

        while(iter1.hasNext()) {
            System.out.print(iter1.next());
        }

        System.out.println("-04");
    }
}
