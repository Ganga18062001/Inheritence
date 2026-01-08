package HybridInheritence;

class Appliance {
    void power() {
        System.out.println("Appliance power");
    }
}

class Machine extends Appliance {
    void run() {
        System.out.println("Machine running");
    }
}

class Washer extends Machine {
    void wash() {
        System.out.println("Washing clothes");
    }
}

class Grinder extends Machine {
    void grind() {
        System.out.println("Grinding");
    }
}

public class Hybrid10 {
    public static void main(String[] args) {
        Grinder grinder = new Grinder();
        grinder.grind();
        grinder.run();
        grinder.power();

        Washer washer = new Washer();
        washer.wash();
        washer.run();
        washer.power();

    }
}
