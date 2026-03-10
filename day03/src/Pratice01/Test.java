package Pratice01;

public class Test{
    public static void main(String[] args){
        // 完成父类引用order01，指向子类DidaOrder对象，传入参数值（地址：太白南路悦熙广场，电话：13720721794，订单里程：17.6）
        // ???
        Order order01 = new DidaOrder("太白南路悦熙广场","13720721794",17.6);
        System.out.println(order01.toString());


        // 打印输出order01，观察结果
        // ???
        System.out.println(order01);
        // 调用sendMessage()方法，观察结果
        // ???
        order01.sendMessage();
    }
}