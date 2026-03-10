package StaticUse;

public class Demo03 {
    public static void main(String[] args) {
        FU f1=new FU();
        System.out.println("----------------");
        FU f2=new FU(18);
        System.out.println("----------------");
        Zi z1=new Zi();
        System.out.println("----------------");
        Zi z2=new Zi(15);
    }
}
//类加载的顺序：
//1.静态代码块-只会加载一次，且是在类加载的时候执行的
//2.构造代码块-每次创建对象的时候都会执行
//3.构造方法
