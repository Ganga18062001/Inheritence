package herachical;

class Bank {
    void interestRate() {
        System.out.println("Bank interest rate");
    }
}

class SBI extends Bank {
    void sbiRate() {
        System.out.println("SBI rate is 6%");
    }
}

class HDFC extends Bank {
    void hdfcRate() {
        System.out.println("HDFC rate is 7%");
    }
}

public class Her5 {
    public static void main(String[] args) {
        SBI s = new SBI();
        s.interestRate();
        s.sbiRate();

        HDFC h = new HDFC();
        h.interestRate();
        h.hdfcRate();
    }
}
