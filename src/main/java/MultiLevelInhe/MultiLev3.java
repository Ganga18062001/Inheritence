package MultiLevelInhe;

class Person {
    void walk() {
        System.out.println("Person walks");
    }
}

class Employee1 extends Person {
    void work() {
        System.out.println("Employee works");
    }
}

class Manager extends Employee1 {
    void manage() {
        System.out.println("Manager manages team");
    }
}

public class MultiLev3 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.walk();
        m.work();
        m.manage();
    }
}
