package SingleInheritnce;

class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Area of rectangle");
    }
}

public class SingleInh4 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.draw();
        r.area();
    }
}
