package MultiLevelInhe;

class Device {
    void deviceType() {
        System.out.println("Electronic device");
    }
}

class Computer extends Device {
    void compute() {
        System.out.println("Computing data");
    }
}

class Laptop extends Computer {
    void portability() {
        System.out.println("Laptop is portable");
    }
}


public class MultiLev8 {
    public static void main(String[] args) {
        Laptop lap = new Laptop();
        lap.portability();
        lap.compute();
        lap.deviceType();

    }
}
