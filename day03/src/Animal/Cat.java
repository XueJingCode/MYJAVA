package Animal;

public class Cat extends Animal {
    public Cat(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String something) {
        System.out.println("这是子类的eat方法：cat喜欢吃"+something);
    }

    public void catchMouse (){
        System.out.println("Cat 抓老鼠");
    }
}
