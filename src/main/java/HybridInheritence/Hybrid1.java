package HybridInheritence;

class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Puppy extends Dog {
    void weep() {
        System.out.println("Puppy weeps");
    }
}

class Cat extends Dog {
    void meow() {
        System.out.println("Cat meows");
    }
}

public class Hybrid1 {
    public static void main(String[] args) {

        Puppy puppy = new Puppy();
        puppy.weep();
        puppy.eat();
        puppy.bark();

        Cat cat = new Cat();
        cat.meow();
        cat.eat();
        cat.bark();
    }
}
