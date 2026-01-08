package herachical;

class Appliance {
    void powerOn() {
        System.out.println("Appliance powered on");
    }
}

class WashingMachine extends Appliance {
    void wash() {
        System.out.println("Washing clothes");
    }
}

class Refrigerator extends Appliance {
    void cool() {
        System.out.println("Cooling items");
    }
}


public class Her10 {
    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();
        w.powerOn();
        w.wash();

        Refrigerator r = new Refrigerator();
        r.powerOn();
        r.cool();
    }
}
