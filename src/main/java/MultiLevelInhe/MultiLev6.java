package MultiLevelInhe;
class Electronics {
void powerOn() {
    System.out.println("Electronics powered on");
}
}

class Mobile extends Electronics {
    void call() {
        System.out.println("Making a call");
    }
}

class Smartphone extends Mobile {
    void internet() {
        System.out.println("Browsing internet");
    }
}

public class MultiLev6 {
    public static void main(String[] args) {
        Smartphone sp = new Smartphone();
        sp.powerOn();
        sp.call();
        sp.internet();
    }
}
