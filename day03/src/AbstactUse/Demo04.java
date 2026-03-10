package AbstactUse;

public class Demo04 {
    public static void main(String[] args) {

        Shape[] shapes={new Circle(),new Triangle(),new Star(),new Flower()};
        for(Shape shape:shapes){
            shape.draw();
        }

        Shape s1=new Circle();
    }
}
