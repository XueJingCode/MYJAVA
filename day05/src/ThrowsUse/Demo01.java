package ThrowsUse;

public class Demo01 {
    public static void main(String[] args)throws Exception {
        divide1(10,1);
        divide2(10,0);
        System.out.printf("end");
    }

    public static void divide1(int a,int b)throws ArithmeticException{
        System.out.println(a/b);
    }
    public static void divide2(int a,int b)throws Exception{
        System.out.println(a/b);
    }
}
