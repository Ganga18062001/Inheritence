package org.example;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Parent{
    void dispaly(){
        System.out.println("dispaly parent method");
    }
}

class Child extends Parent{
    void push(){
        System.out.println("child class");
    }

}

public class Main {
    public static void main(String[] args) {

        Child a = new Child();
        a.dispaly();
        a.push();

    }
}