package HybridInheritence;

class Bank {
    void bankName() {
        System.out.println("Bank");
    }
}

class SBI extends Bank {
    void branch() {
        System.out.println("SBI Branch");
    }
}

class Savings extends SBI {
    void savingsAccount() {
        System.out.println("Savings Account");
    }
}

class Current extends SBI {
    void currentAccount() {
        System.out.println("Current Account");
    }
}


public class Hybrid4 {
    public static void main(String[] args) {
        Savings s = new Savings();
        s.bankName();
        s.branch();
        s.savingsAccount();

        Current c = new Current();
        c.bankName();
        c.branch();
        c.currentAccount();
    }
}
