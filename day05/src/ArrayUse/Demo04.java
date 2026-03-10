package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo04 {
    public static void main(String[] args) {
    ArrayList<String> arrayList = new ArrayList<String>();
    arrayList.addAll(Arrays.asList("1107","星跃夜","小好"));

    System.out.println("元素的个数为；"+arrayList.size());

    String str = arrayList.get(1);
    System.out.println("索引为1的元素为："+str);

    int index = arrayList.indexOf(str);
    System.out.println("元素"+str+"的索引为："+index);

    boolean b1=arrayList.contains("1107");
    System.out.println("是否包含1107："+b1);

    System.out.println("集合是否为空："+arrayList.isEmpty());

    List<String> list = arrayList.subList(0,arrayList.size());
    System.out.println(list);

    System.out.println("集合astayList和list是否一样："+arrayList.equals(list));
    }
}
