class Shape {
    void draw() {
        System.out.println("drawing...");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("drawing rectangle...");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("drawing circle...");
    }
}

class Triangle extends Shape {
    @Override
    void draw() {
        System.out.println("drawing triangle...");
    }
}

public class Main {
    public static void main(String[] args) {
        Shape s1 = new Rectangle();
        Shape s2 = new Circle();
        Shape s3 = new Triangle();

        s1.draw();
        s2.draw();
        s3.draw();
    }
}
