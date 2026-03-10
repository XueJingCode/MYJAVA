package pratice;
//题目 3：检查两个字符串是否 “大概相同”
public class CheckSimilarStrings {
    public static void main(String[] args) {
        String str1 = "abcd";
        String str2 = "afhd";
        boolean isSimilar = checkSimilar(str1, str2);
        System.out.println("两个字符串是否大概相同：" + isSimilar);
    }
    public static boolean checkSimilar(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        return str1.charAt(0) == str2.charAt(0) && str1.charAt(str1.length() - 1) == str2.charAt(str2.length() - 1);
    }
}
