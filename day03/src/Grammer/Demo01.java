package Grammer;

public class Demo01 {
    public static void main(String[] args) {
        Student stu = new Student();
        stu.name = "张三";
        stu.age = 18;
        stu.content = "Java";
        stu.conditon = "专心致志的";
        stu.study();
        stu.eat("螺蛳粉");

        Teacher tea1 = new Teacher();
        tea1.setAge(30);
        tea1.setName("李四");
        tea1.setConditon("亢奋的");
        tea1.teach();
        tea1.eat("火鸡面");

        Teacher tea2 = new Teacher(35, "某人", "C++", "平静的");
        tea2.teach();
        tea2.eat("火锅");
    }
}
