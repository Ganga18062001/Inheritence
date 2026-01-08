package MultiLevelInhe;

class Company {
    void companyName() {
        System.out.println("ABC Company");
    }
}

class Department extends Company {
    void deptName() {
        System.out.println("IT Department");
    }
}

class Employee extends Department {
    void empDetails() {
        System.out.println("Employee details");
    }
}

public class MultiLev7 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.companyName();
        e.deptName();
        e.empDetails();
    }
}
