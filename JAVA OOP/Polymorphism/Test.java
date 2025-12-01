package Polymorphism;

public class Test {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.sayHello();
        Dog dog = new Dog();
        dog.sayBye();
        dog.sayHello();
        Cat cat = new Cat();
        cat.sayBye();
        cat.sayHello();

    }
}
