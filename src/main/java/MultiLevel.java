class Parent1{
    void welcome(){
        System.out.println("Welcome to the inheritence");
    }
}
class Child1 extends Parent1{
    void great(){
        System.out.println("I am the great");
    }
}
class Child2 extends Child1{
    void best(){
        System.out.println("I am the best");
    }
}

public class MultiLevel {
    public static void main(String[] args) {
        Child2 ch = new Child2();
        ch.best();
        ch.great();
        ch.welcome();

        Child1 c1 = new Child1();
        c1.great();
        c1.welcome();


    }
}
