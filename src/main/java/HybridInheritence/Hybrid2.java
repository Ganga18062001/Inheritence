package HybridInheritence;

class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car drives");
    }
}

class Sedan extends Car {
    void luxury() {
        System.out.println("Sedan is luxury");
    }
}

class SUV extends Car {
    void offRoad() {
        System.out.println("SUV off-road");
    }
}

public class Hybrid2 {
    public static void main(String[] args) {
        Sedan s = new Sedan();
        s.start();
        s.drive();
        s.luxury();

        SUV u = new SUV();
        u.start();
        u.drive();
        u.offRoad();
    }
}
