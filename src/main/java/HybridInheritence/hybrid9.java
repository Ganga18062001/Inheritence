package HybridInheritence;

class Education {
    void system() {
        System.out.println("Education system");
    }
}

class School extends Education {
    void schoolName() {
        System.out.println("School name");
    }
}

class Student extends School {
    void study() {
        System.out.println("Student studies");
    }
}

class Teacher extends School {
    void teach() {
        System.out.println("Teacher teaches");
    }
}

public class hybrid9 {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.teach();
        teacher.system();
        teacher.schoolName();

        Student student = new Student();
        student.study();
        student.system();
        student.schoolName();

    }
}
