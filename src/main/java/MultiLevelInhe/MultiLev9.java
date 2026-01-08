package MultiLevelInhe;

class Food {
    void eat() {
        System.out.println("Eating food");
    }
}

class FastFood extends Food {
    void quickServe() {
        System.out.println("Fast food service");
    }
}

class Pizza extends FastFood {
    void flavor() {
        System.out.println("Cheesy pizza");
    }
}

public class MultiLev9 {
    public static void main(String[] args) {
        Pizza pi = new Pizza();
        pi.flavor();
        pi.eat();
        pi.quickServe();
    }
}
