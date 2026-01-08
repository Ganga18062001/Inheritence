class Animal{
    void drink(){
        System.out.println("Animal drink a  water");
    }
}
class Cat extends Animal{
    void run(){
        System.out.println("cat is a animal ");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dod is a animal");
    }
}


public class HierarchicalInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.drink();
        dog.bark();

        Cat cat = new Cat();
        cat.run();
        cat.drink();
    }
}
