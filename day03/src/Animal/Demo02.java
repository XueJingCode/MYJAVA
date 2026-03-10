package Animal;

public class Demo02 {
    public static void main(String[] args) {
        // 向上转型
        Animal c1 = new Cat(5, "黑色");
        c1.eat("小鱼干");

        Animal d1 = new Dog(6, "白色");  // 这里之前错误地写成了Cat，已修正为Dog
        d1.eat("骨头");

        Person01 per1 = new Person01();
        Cat c2 = new Cat(5, "黑色");
        per1.keepPet(c2, "小鱼干1");

        Dog dog = new Dog(3, "黄色");
        per1.keepPet(dog, "肉骨头");
        dog.lookHome();
    }
}
