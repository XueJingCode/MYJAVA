package homework;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        System.out.println("请选择游戏\n"+"A.单机游戏\n"+"B.双人游戏\n"+"C.退出游戏\n");
        String optionString=new Scanner(System.in).nextLine();
        switch (optionString){
            case "A":
                System.out.println("已选择游戏A.单机游戏");
                break;
            case "B":
                System.out.println("已选择游戏B.双人游戏");
                break;
            case "C":
                System.out.println("已退出游戏");
                break;
            default:
                System.out.println("输入错误");
                break;
        }
    }
}
