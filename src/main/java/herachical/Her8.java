package herachical;

class Mobile {
    void call() {
        System.out.println("Calling...");
    }
}

class Android extends Mobile {
    void playStore() {
        System.out.println("Using Play Store");
    }
}

class iPhone extends Mobile {
    void appStore() {
        System.out.println("Using App Store");
    }
}

public class Her8 {
    public static void main(String[] args) {
        Android a = new Android();
        a.call();
        a.playStore();

        iPhone i = new iPhone();
        i.call();
        i.appStore();
    }
}
