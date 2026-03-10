package Car;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        HashMap<Car,Integer> map=new HashMap<Car,Integer>();
        map.put(new Car("奥拓",100),10000);
        map.put(new Car("宝马",200),20000);
        map.put(new Car("奔驰",300),30000);
        map.put(new Car("宝马",200),50000);

        
        System.out.println(map);

    }
}
