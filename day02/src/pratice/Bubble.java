package pratice;

public class Bubble {
    public static void main(String[] args) {
        String[] singerArray = { "李荣浩", "盘尼西林", "王菲",
                "王贰浪", "鹿先森乐队", "孙燕姿", "G.E.M.邓紫棋",
                "方大同", "品冠儿子" };
        for(int i=0;i<singerArray.length-1;i++){
            for(int j=0;j<singerArray.length-1-i;j++)
            {
                if(singerArray[j].length()>singerArray[j+1].length()){
                    String temp = singerArray[j];
                    singerArray[j] = singerArray[j+1];
                    singerArray[j+1] = temp;
                }
            }
        }
        System.out.println("排序后的结果为：");
        for(int i=0;i<singerArray.length-1;i++){
            System.out.println(singerArray[i]);
        }
    }
}
