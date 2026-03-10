package Animal;

public class Demo02 {
    public static void main(String[] args) {
//强调跑的本领
        IRunning r1=new Dog("小白");
        r1.run();
        IRunning r2=new Frog("小绿");
        r2.run();
        IRunning r3=new Duck("小鸭子1");
        r3.run();

        System.out.printf("-----------\n");
//强调游泳的本领
        ISwiming s1=new Frog("小绿");
        s1.swim();
        ISwiming s2=new Duck("小鸭子2");
        s2.swim();

        System.out.printf("-----------\n");
//向下转型
        if(s2 instanceof Duck){
            Duck d1=(Duck)s2;
            d1.fly();
        }

        if(s2 instanceof IFlying){
            IFlying d1=(IFlying)s2;
            d1.fly();
        }

    }
}
