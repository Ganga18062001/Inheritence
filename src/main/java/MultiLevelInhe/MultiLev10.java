package MultiLevelInhe;
class Education {
    void system() {
        System.out.println("Education system");
    }
}

class School extends Education {
    void schoolName() {
        System.out.println("ABC School");
    }
}

class Student extends School {
    void study() {
        System.out.println("Student studies");
    }
}

public class MultiLev10 {
    public static void main(String[] args) {
        Student st = new Student();
        st.study();
        st.schoolName();
        st.system();
    }
}
