package HybridInheritence;

class Person {
    void walk() {
        System.out.println("Person walks");
    }
}

class Employee extends Person {
    void work() {
        System.out.println("Employee works");
    }
}

class Developer extends Employee {
    void code() {
        System.out.println("Developer codes");
    }
}

class Tester extends Employee {
    void test() {
        System.out.println("Tester tests");
    }
}

public class Hybrid3 {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.walk();
        d.work();
        d.code();

        Tester t = new Tester();
        t.walk();
        t.work();
        t.test();
    }
}
