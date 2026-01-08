package SingleInheritnce;

class Bank {
    void rateOfInterest() {
        System.out.println("Bank interest rate");
    }
}

class SBI extends Bank {
    void showRate() {
        System.out.println("SBI interest rate is 6%");
    }
}

public class SingleInh5 {
    public static void main(String[] args) {
        SBI s = new SBI();
        s.rateOfInterest();
        s.showRate();
    }
}
