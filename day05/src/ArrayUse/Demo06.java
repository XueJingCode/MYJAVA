package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;

public class Demo06 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.addAll(Arrays.asList("1107","星跃夜","小好","546","999"));
        System.out.println("初始集合元素为："+arrayList);

        String str=arrayList.remove(1);
        System.out.println("删除的元素为："+str);
        System.out.println("删除后的集合元素为："+arrayList);

        boolean b1=arrayList.remove("小好");
        System.out.println("删除的元素是否成功："+b1);
        System.out.println("删除后的集合元素为："+arrayList);

        arrayList.clear();
        System.out.println("清除后的集合元素个数为："+arrayList.size());
    }

}
