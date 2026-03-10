package Animal;

public class Animal {
    protected int age;
    protected String color;

    public  Animal(int age,String color) {
        this.age = age;
        this.color = color;
    }
    public void eat(String something) {
        System.out.println("这是父类的eat方法");

    }

}
