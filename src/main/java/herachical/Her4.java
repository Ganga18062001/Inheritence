package herachical;

class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Circle extends Shape {
    void areaCircle() {
        System.out.println("Area of circle");
    }
}

class Rectangle extends Shape {
    void areaRectangle() {
        System.out.println("Area of rectangle");
    }
}

public class Her4 {
    public static void main(String[] args) {

        Circle c = new Circle();
        c.draw();
        c.areaCircle();

        Rectangle r = new Rectangle();
        r.draw();
        r.areaRectangle();
    }
}
