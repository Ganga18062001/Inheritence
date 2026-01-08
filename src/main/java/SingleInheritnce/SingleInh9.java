package SingleInheritnce;

class Teacher {
    void teach() {
        System.out.println("Teaching students");
    }
}

class MathTeacher extends Teacher {
    void subject() {
        System.out.println("Teaching Mathematics");
    }
}

public class SingleInh9 {
    public static void main(String[] args) {
        MathTeacher mt = new MathTeacher();
        mt.teach();
        mt.subject();
    }
}
