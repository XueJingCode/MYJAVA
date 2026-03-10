package StaticUse;

public class FU {
    protected int age;
    //静态代码块只会执行一次，且是在类加载的时候执行的
    static{
        System.out.println("Fu类静态代码块");
    }

    {
        System.out.printf("Oh my god,Fu类构造代码块");
    }

    public FU()
    {
        System.out.println("Fu类无参构造方法");
    }

    public FU(int age)
    {
        System.out.println("Fu类有参构造方法");
        this.age = age;
    }
}

class Zi extends FU{
    //静态代码块只会执行一次，且是在类加载的时候执行的
    static{
        System.out.println("Zi类静态代码块");
    }

    {
        System.out.printf("Oh my god,Zi类构造代码块");
    }

    public Zi(){
        super();
        System.out.println("Zi类无参构造方法");
    }

    public Zi(int age){
        super(age);
        System.out.println("Zi类有参构造方法");
    }
}

