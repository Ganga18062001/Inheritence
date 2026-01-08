package SingleInheritnce;
class Account {
    void deposit() {
        System.out.println("Money deposited");
    }
}

class SavingsAccount extends Account {
    void interest() {
        System.out.println("Interest added");
    }
}

public class SingleInh8 {
        public static void main(String[] args) {
            SavingsAccount sa = new SavingsAccount();
            sa.deposit();
            sa.interest();
        }
}
