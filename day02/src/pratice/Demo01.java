package pratice;

import java.util.Scanner;

public class Demo01 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("求和，请输入一个数字：");
        int number1=sc.nextInt();
        sumUp(number1);
        System.out.println("判断数字，请输入一个数字：");
        int number2=sc.nextInt();
        System.out.println(signOf(number2));
        System.out.println("判断a,b,c中的最小值，请输入一个数字：");
        System.out.println("请输入：a");
        int a=sc.nextInt();
        System.out.println("请输入：b");
        int b=sc.nextInt();
        System.out.println("请输入：c");
        int c=sc.nextInt();
        System.out.println("a"+"b"+"c"+"中的最小值为："+min(a,b,c));
    }

    public static void sumUp(int n) {
        if(n>0) {
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("1到" + n + "的所有整数的和为" + sum);
        }
        else {
            System.out.println("请输入正整数！" );
        }
    }

    public static int signOf(int n) {
        if(n==0){
            return 0;
        }else if(n<0){
            return 1;
        }else{
            return -1;
        }
    }

    public static int min(int a,int b,int c) {
        return Math.min(a,Math.min(b,c));
    }
}
