package Grammer;

public class Student extends Person {
    public String name;
    public int age;
    public String content;//学习内容
    public String conditon;

    public void study() {
        System.out.println("年龄为 " + age + "的"+name+" 正在"+conditon+"学 " + content);
    }
    public void eat(String food) {
        System.out.println("年龄为 " + age + "的"+name+" 正在吃 " + food);
    }
}
