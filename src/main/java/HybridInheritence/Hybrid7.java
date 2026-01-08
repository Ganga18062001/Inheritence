package HybridInheritence;

class Company {
    void policy() {
        System.out.println("Company policy");
    }
}

class Department extends Company {
    void dept() {
        System.out.println("Department");
    }
}

class HR extends Department {
    void recruit() {
        System.out.println("HR recruits");
    }
}

class Finance extends Department {
    void salary() {
        System.out.println("Finance salary");
    }
}

public class Hybrid7 {
    public static void main(String[] args) {
        HR h = new HR();
        h.policy();
        h.dept();
        h.recruit();

        Finance f = new Finance();
        f.policy();
        f.dept();
        f.salary();
    }
}
