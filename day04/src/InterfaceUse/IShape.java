package InterfaceUse;

public interface IShape {
    public abstract void draw();
    public abstract void test();
}
    class Circle implements IShape{
        @Override
        public void draw() {
            System.out.println("Circle");
        }
        @Override
        public void test() {
            System.out.println("Circle中的test方法");
        }
    }

    abstract class Triangle implements IShape {
        @Override
        public void draw() {
            System.out.println("Triangle");
        }
    }

    class ruiJiaoTriangle extends Triangle{
        @Override
        public void test() {
            System.out.println("ruiJiaoTriangle中的test方法");
        }
        @Override
        public void draw() {
            System.out.println("RuiJiaoTriangle中的test方法");
        }
    }

