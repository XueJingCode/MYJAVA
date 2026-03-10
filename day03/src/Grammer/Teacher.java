package Grammer;

public class Teacher extends Person {

    public Teacher(){
        //系统默认去调用父类的无参构造
        System.out.println("我使用无参构造正要创建Teach对象");
    }

    public Teacher(int age, String name, String content, String conditon) {
        //系统默认去调用父类的无参构造如果不想使用默认的调用，可以使用super()手动调用父类的有参构造方法
        super( age ,name , content ,conditon );
        this.age = age;
        this.name = name;
        this.content = content;
        this.conditon = conditon;
        System.out.println("我使用有参构造正要创建Teach对象");
    }




    public void teach() {
        System.out.println("年龄为 " + age + "的"+name+" 正在"+conditon+"讲 " + content);
    }


}
