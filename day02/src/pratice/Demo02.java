package pratice;


public class Demo02 {
    public static void main(String[] args) {
       Person p1=new Person();
       p1.name="徐明浩";
       p1.age=28;
       p1.sex='男';
       p1.weight=60.5;

       p1.eat("米饭");
       String result=p1.showMessage();
       System.out.println(result);
        System.out.println(p1);

    }
}
