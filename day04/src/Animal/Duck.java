package Animal;

public class Duck extends Animal implements ITest,IFlying{

    public Duck(String name){
            super(name);
        }
    @Override
    public void run() {
        System.out.println("Duck" + name + "is running");
    }

    @Override
    public void swim() {
        System.out.println("Duck" + name + "is swiming");
    }

    @Override
    public void fly() {
        System.out.println("Duck" + name + "is flying");
    }
}
