package homework;
//输出所有三位数的水仙花数
public class NarcissisticNumbe {
    public static void main(String[] args) {
        for (int i = 100; i < 1000; i++) {
            int hundred = i / 100;
            int ten = (i /10)% 10;
            int units = i%10;
            if (hundred*hundred*hundred+ten*ten*ten+units*units*units==i){
                System.out.println(i);
            }
        }
    }
}
