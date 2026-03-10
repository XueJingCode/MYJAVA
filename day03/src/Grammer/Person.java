package Grammer;

public class Person {

    protected int age;
    protected String name;
    protected String content;//讲课内容
    protected String conditon;

    public Person(){
        System.out.println("我使用无参构造正要创建Person对象");
    }

    public Person(int age, String name, String content, String conditon) {
        this.age = age;
        this.name = name;
        this.content = content;
        this.conditon = conditon;
        System.out.println("我使用有参构造正要创建Person对象");
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setConditon(String conditon) {
        this.conditon = conditon;
    }

    public String getConditon() {
        return conditon;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void eat(String food) {
        System.out.println("年龄为 " + age + "的"+name+" 正在吃 " + food);
    }

}
