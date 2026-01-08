package MultiLevelInhe;
class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Rectangle extends Shape {
    void areaRectangle() {
        System.out.println("Area of rectangle");
    }
}

class Square extends Rectangle {
    void areaSquare() {
        System.out.println("Area of square");
    }
}

public class MultiLev4 {
    public static void main(String[] args) {
        Square s = new Square();
        s.draw();
        s.areaRectangle();
        s.areaSquare();
    }
}
