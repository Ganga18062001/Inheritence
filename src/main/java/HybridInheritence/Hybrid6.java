package HybridInheritence;

class Electronics {
    void powerOn() {
        System.out.println("Electronics ON");
    }
}

class Mobile extends Electronics {
    void call() {
        System.out.println("Calling");
    }
}

class Android extends Mobile {
    void playStore() {
        System.out.println("Play Store");
    }
}

class iPhone extends Mobile {
    void appStore() {
        System.out.println("App Store");
    }
}

public class Hybrid6 {
    public static void main(String[] args) {
        Android android = new Android();
        android.playStore();
        android.call();
        android.powerOn();

        iPhone i = new iPhone();
        i.appStore();
        i.call();
        i.powerOn();

    }
}
