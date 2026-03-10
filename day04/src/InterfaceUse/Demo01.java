package InterfaceUse;

public class Demo01 {
    public static void main(String[] args) {
        //向上转型
        IShape s = new ruiJiaoTriangle();
        s.draw();
        s.test();

        //向下转型
        ruiJiaoTriangle t = new ruiJiaoTriangle();
        t.draw();
        t.test();
    }
}
