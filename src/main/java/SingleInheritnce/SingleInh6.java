package SingleInheritnce;

class Mobile {
    void call() {
        System.out.println("Calling...");
    }
}

class Smartphone extends Mobile {
    void internet() {
        System.out.println("Using internet");
    }
}

public class SingleInh6 {
    public static void main(String[] args) {
        Smartphone sp = new Smartphone();
        sp.call();
        sp.internet();
    }
}
