package StaticUse;

public class Demo01 {
    public static void main(String[] args) {
        Student s1=new Student("张三",18);
        Student s2=new Student("李四",19);

        s1.age=19;
        s1.schoolName="西安建筑科技大学";
        Student.schoolName="陕西建筑科技大学";
        System.out.println(s1);
        System.out.println(s2);

    }
}
