package MultiLevelInhe;
class Bank {
    void bankName() {
        System.out.println("Bank name");
    }
}

class SBI extends Bank {
    void branch() {
        System.out.println("SBI branch");
    }
}

class Account extends SBI {
    void accountType() {
        System.out.println("Savings account");
    }
}

public class MultiLev5 {
    public static void main(String[] args) {
        Account a = new Account();
        a.bankName();
        a.branch();
        a.accountType();
    }
}
