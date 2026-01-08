package herachical;

class Person {
    void walk() {
        System.out.println("Person walks");
    }
}

class Student extends Person {
    void study() {
        System.out.println("Student studies");
    }
}

class Teacher extends Person {
    void teach() {
        System.out.println("Teacher teaches");
    }
}

public class Her3 {
    public static void main(String[] args) {
        Student s = new Student();
        s.walk();
        s.study();

        Teacher t = new Teacher();
        t.walk();
        t.teach();
    }
}
