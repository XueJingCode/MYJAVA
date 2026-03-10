package pratice;
//题目 2：查找最长城市名称
public class LongestCity {
    public static void main(String[] args) {
        String city1 = "连云港",city2 = "宝鸡",city3 = "兴安锡林郭勒";
        String longestcity=city1;
        if(city2.length()>longestcity.length()){
            longestcity=city2;
        }
        if(city3.length()>longestcity.length()){
            longestcity=city3;
        }
        System.out.println(longestcity);
    }
}
