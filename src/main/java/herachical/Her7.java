package herachical;

class Account {
    void openAccount() {
        System.out.println("Account opened");
    }
}

class SavingsAccount extends Account {
    void savingsDetails() {
        System.out.println("Savings account");
    }
}

class CurrentAccount extends Account {
    void currentDetails() {
        System.out.println("Current account");
    }
}

public class Her7 {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount();
        sa.openAccount();
        sa.savingsDetails();

        CurrentAccount ca = new CurrentAccount();
        ca.openAccount();
        ca.currentDetails();
    }
}
