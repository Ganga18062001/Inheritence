
class Parent{
    void a(){
        System.out.println("Parent class of a");
    }
    void b(){
        System.out.println("parent b");
    }

}
class ab extends Parent{
    void dd(){
        int age = 25;
        System.out.println("My age is "+age);
    }
}
public class Single_inheritence {
    public static void main(String[] args) {
        ab ch = new ab();
        ch.dd();
        ch.dd();
        ch.a();
        ch.b();

    }
}
