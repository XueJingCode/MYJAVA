package AbstactUse;

public abstract class Shape {
    public abstract void draw();
}

class Circle extends Shape {
    public void draw() {
        System.out.println("Circle");
    }
}

class Triangle extends Shape {
    public void draw() {
        System.out.println("Triangle");
    }
}

class Star extends Shape {
    public void draw() {
        System.out.println("Star");
    }
}

class Flower extends Shape {
    public void draw() {
        System.out.println("Flower");
    }
}
