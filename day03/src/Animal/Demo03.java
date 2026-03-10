package Animal;

public class Demo03 {
    public static void main(String[] args) {
        Animal a1=new Animal(8,"黑白相间");

        if(a1 instanceof Cat){
            Cat c1=(Cat)a1;
            c1.eat("猫粮");
            c1.catchMouse();
        }else{
            System.out.println("a1不是Cat类型");
        }

    }
}
