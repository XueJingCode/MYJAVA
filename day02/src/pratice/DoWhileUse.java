package pratice;

public class DoWhileUse {
    public static void main(String[] args) {
        String[] music = { "Midnight River", "年轻的国王们", "Play Da Song 开始播放",
                "Leave The Door Open", "Humarig Bolay 爱你成瘾","Falling下坠",
                "危险关系", "夜是克莱因蓝的忧伤", "江浙HOOD" };
        int i = 0;
        do {
            char firstChar = music[i].charAt(0);
            if ((firstChar >= 'a' && firstChar <= 'z') || (firstChar >= 'A' && firstChar <= 'Z')) {
                System.out.println(music[i]);
            }
            i++;
        } while (i < music.length);
    }
}