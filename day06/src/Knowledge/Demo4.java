package Knowledge;

import java.util.*;

public class Demo4 {
    public static void main(String[] args) {
        HashMap<String,String> map = new HashMap<>();

        map.put("陕西","610");
        map.put("甘肃","620");
        map.put("青海","630");
        map.put("宁夏","640");

        System.out.println(map);
//输出键值对
        Set<String> set = map.keySet();
        for(String Key : set){
            System.out.println("键是："+Key+"值为"+map.get(Key));
        }
//输出值
        Collection<String> values = map.values();
        Iterator<String> iter=values.iterator();
        while(iter.hasNext()){
            System.out.println(iter.next());
        }

        Set<Map.Entry<String,String>> entries=map.entrySet();
        for(Map.Entry<String,String> entry:entries){
            System.out.println("键为："+entry.getKey()+"值为："+entry.getValue());
        }

    }
}
