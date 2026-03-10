package Animal;

public class Dog extends Animal implements IRunning{

    public Dog(String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Dog"+name+"is running");
    }
}
