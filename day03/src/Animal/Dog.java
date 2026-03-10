package Animal;

public class Dog extends Animal{
    public  Dog(int age,String color){
        super(age,color);
    }

    @Override
    public void eat(String something){
        System.out.println("这是子类的eat方法：dog喜欢吃"+something);
    }

    public void lookHome(){
        System.out.println("Dog 看家");
    }
}
