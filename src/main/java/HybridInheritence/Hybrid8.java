package HybridInheritence;

class Device {
    void type() {
        System.out.println("Device");
    }
}

class Computer extends Device {
    void compute() {
        System.out.println("Computing");
    }
}

class Laptop extends Computer {
    void portable() {
        System.out.println("Portable laptop");
    }
}

class Desktop extends Computer {
    void heavy() {
        System.out.println("Heavy desktop");
    }
}


public class Hybrid8 {
    public static void main(String[] args) {
        Desktop desktop = new Desktop();
        desktop.heavy();
        desktop.type();
        desktop.compute();

        Laptop laptop = new Laptop();
        laptop.portable();
        laptop.type();
        laptop.compute();
    }
}
