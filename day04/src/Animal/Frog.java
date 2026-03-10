package Animal;

public class Frog extends Animal implements ITest {

    public Frog(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Frog" + name + "is running");
    }

    @Override
    public void swim() {
        System.out.println("Frog" + name + "is swiming");
    }
}
