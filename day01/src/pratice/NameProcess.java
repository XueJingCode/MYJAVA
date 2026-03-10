package pratice;
//题目 1：姓名匿名化处理
public class NameProcess {
    public static void main(String[] args) {
        String name = "林黛玉";
        String str =name.length()==2?"某":"某某";
        char firstChar = name.charAt(0);
        String anonymous=firstChar+str;
        System.out.println(anonymous);
    }
}
