package JAVA;

// Parent class
class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class overrides method
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks ");
    }
}

// Another child class
class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cat meows ");
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {
        Animal a1 = new Dog(); // upcasting
        Animal a2 = new Cat();

        a1.makeSound();  // Dog’s version
        a2.makeSound();  // Cat’s version
    }
}
