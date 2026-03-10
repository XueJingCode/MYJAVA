package StaticUse;

public class Student {
    public String name;
    public int age;

    public static String schoolName="建大";

    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }

    public static void study(String schoolName){
        System.out.printf("建大的学生喜欢学习");
        System.out.println(Student.schoolName);
    }

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", age=" + age + '}';
    }

}
