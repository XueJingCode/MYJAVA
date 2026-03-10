package Knowledge;

import java.util.HashMap;

public class Demo1 {
    public static void main(String[] args) {
        HashMap<String,String> map=new HashMap<String,String>();

        String oldvalue1 = map.put("陕西","610");
        String oldvalue2 = map.put("甘肃","620");
        String oldvalue3 = map.put("青海","630");
        String oldvalue4 = map.put("宁夏","640");
        String oldvalue5 = map.put("西藏","650");
        System.out.println(map);
        System.out.println(oldvalue1);
        System.out.println(oldvalue2);
        System.out.println(oldvalue3);
        System.out.println(oldvalue4);
        System.out.println(oldvalue5);

        String oldvalue6 = map.putIfAbsent("海南","650");
        System.out.println(oldvalue6);
        System.out.println(map);

        String oldvalue7 = map.putIfAbsent("陕西","61");
        System.out.println(oldvalue7);
        System.out.println(map);

        String value=map.get("陕西1");
        System.out.println("键陕西1的对应值是："+value);

        String value1=map.getOrDefault("陕西1","不知道");
        System.out.println("键陕西的对应值是："+value1);
    }
}
