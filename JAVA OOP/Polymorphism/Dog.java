package Polymorphism;

public class Dog extends Animal {
    @Override
    public void sayHello() {
        System.out.println("Bark");
    }

    @Override
    public void sayBye() {
        System.out.println("Bark Bark");
    }
}
