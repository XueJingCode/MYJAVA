package Knowledge;

import java.util.HashMap;
import java.util.Map;

public class Demo0 {
    public static void main(String[] args) {
        String inputString = "ajioiesfbwwo";
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<inputString.length();i++){
            char c=inputString.charAt(i);
            Integer num = map.get(c);
            if(num==null){
                map.put(c,1);
            } else {
                map.put(c,num+1);
            }
        }
        System.out.println("字符统计结果：");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println("字符 '" + entry.getKey() + "': " + entry.getValue() + "次");
        }
    }
}
