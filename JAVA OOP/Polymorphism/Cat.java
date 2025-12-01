package Polymorphism;

public class Cat extends Animal {
    @Override
    public void sayHello() {
        System.out.println("Meow");
    }

    @Override
    public void sayBye() {
        System.out.println("Meow Meow");
    }
}
