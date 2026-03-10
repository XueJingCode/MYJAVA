package ArrayUse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Demo07 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.addAll(Arrays.asList("1107","星跃夜","小好","546","999"));
        //Object clone() 克隆一个集合，得到完全一样的集合
        ArrayList<String> CloneArrayList=(ArrayList<String>)arrayList.clone();
        System.out.println("克隆后的集合元素为："+CloneArrayList);

        //使用lambda表达式排序
        arrayList.sort((o1,o2)-> o1.compareTo(o2));
        System.out.println("排序后的集合元素为："+arrayList);

        String[] resultStrings= arrayList.toArray(new String[8]);
        System.out.println("数组元素为："+Arrays.toString(resultStrings));
    };
}

class MyComparator implements Comparator<String> {
    @Override
    public int compare(String o1, String o2) {
        return o1.compareTo(o2);
    }
}
