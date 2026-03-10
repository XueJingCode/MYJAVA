package Pratice01;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Order{
    private String orderId; // 订单编号
    private String address; // 配送地址
    private String phoneNum; // 联系电话

    // 有参构造方法
    public Order(String address,String phoneNum) {
        // 补充注释：下列代码完成的作用是???
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddhhmmss");
        String orderId = formatter.format(LocalDateTime.now());

        // 请完成每个订单编号均以6位随机字母数字（UUID）结尾
        // ???
        String random=UUID.randomUUID().toString().replace("-","").substring(0,6);
        orderId+=random;

        // 保存订单编号、配送地址、联系电话
        this.setOrderId(orderId);
        this.setAddress(address);
        this.setPhoneNum(phoneNum);
    }

    // 抽象方法(约束子类必须重写该方法)
    public abstract void sendMessage();
    // 请重写toString()方法：当前订单的订单编号、配送地址、联系电话
    // 例如：订单【编号：2022032103220cfe7ca,地址:太白南路悦熙广场,联系电话：13720721794】
    // ???
    @Override
    public String toString() {
        return "订单【编号：" + orderId + ",地址:" + address + ",联系电话：" + phoneNum + "】";
    }
    public String getOrderId() {
        return orderId;
    }
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhoneNum() {
        return phoneNum;
    }
    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }
}

