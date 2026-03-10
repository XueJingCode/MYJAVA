package Knowledge;

import java.util.HashMap;
import java.util.Map;

public class Demo2 {
    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();

        String oldvalue1 = map.put("陕西","610");
        String oldvalue2 = map.put("甘肃","620");
        String oldvalue3 = map.put("青海","630");
        String oldvalue4 = map.put("宁夏","640");

        boolean b1=map.containsKey("陕西1");
        System.out.println("键陕西1是否存在："+b1);

        boolean b2=map.containsValue("610");
        System.out.println("值610是否存在："+b2);

        System.out.println("获取元素个数"+map.size());
        System.out.println("获取元素是否为空"+map.isEmpty());

        String oldValueString=map.replace("陕西1","61");
        System.out.println("替换前："+oldValueString);
        System.out.println("替换后："+map);

        boolean b=map.replace("陕西","610","61");
        System.out.println("是否替换成功："+b);
        System.out.println("替换后："+map);

        String delString=map.remove("陕西1");
        System.out.println("删除的元素是："+delString);
        System.out.println("删除后："+map);

        boolean removeB=map.remove("陕西","61");
        System.out.println("删除成功否"+removeB);
        System.out.println("删除后："+map);

    }
}
