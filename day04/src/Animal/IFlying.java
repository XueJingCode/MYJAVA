package Animal;

public interface IFlying {
    void fly();
}

interface IRunning{
    void run();
}

interface ISwiming{
    void swim();
}

interface ITest extends IRunning,ISwiming{

}

