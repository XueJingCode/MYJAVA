package Pratice01;

// 请继承Order父类
public class DidaOrder extends Order{
    private double mileage; // 订单里程

    // 补充完成有参构造方法
    // ???
    public DidaOrder(String address,String phoneNum,double mileage){
        super(address,phoneNum);
        this.mileage = mileage;
    }

    // 请重写sendMessage()方法：输出“滴答司机已抵达指定位置，请您合理安排乘车时间。”
    // ???
    @Override
    public void sendMessage(){
        System.out.println("滴答司机已抵达指定位置，请您合理安排乘车时间。");
    }
    // 请重写toString()方法：当前订单的订单编号、配送地址、联系电话
    // 例如：滴答订单【编号：2022032103220cfe7ca,地址:太白南路悦熙广场,联系电话：13720721794】-【订单里程：17.6公里】
    // ???
    @Override
    public String toString(){
        return "滴答订单【编号：" + getOrderId() + ",地址:" + getAddress() + ",联系电话：" + getPhoneNum() + "】-【订单里程：" + mileage + "公里】";
    }
}