package HybridInheritence;

class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Rectangle area");
    }
}

class Square extends Rectangle {
    void squareArea() {
        System.out.println("Square area");
    }
}

class Cuboid extends Rectangle {
    void volume() {
        System.out.println("Cuboid volume");
    }
}


public class Hybrid5 {
    public static void main(String[] args) {
        Square square = new Square();
        square.squareArea();
        square.area();
        square.draw();

        Cuboid cuboid = new Cuboid();
        cuboid.volume();
        cuboid.draw();
        cuboid.area();
    }
}
