package herachical;

class Company {
    void companyPolicy() {
        System.out.println("Company policy");
    }
}

class HR extends Company {
    void recruit() {
        System.out.println("HR recruits employees");
    }
}

class Finance extends Company {
    void salary() {
        System.out.println("Finance handles salary");
    }
}

public class Her9 {
    public static void main(String[] args) {
        HR h = new HR();
        h.companyPolicy();
        h.recruit();

        Finance f = new Finance();
        f.companyPolicy();
        f.salary();
    }
}
