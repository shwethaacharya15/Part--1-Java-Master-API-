package JAVA;

// Parent class
class Vehicle {
    String brand;
    int speed;

    void start() {
        System.out.println(brand + " started.");
    }

    void stop() {
        System.out.println(brand + " stopped.");
    }
}

// Child class (inherits Vehicle)
class Car extends Vehicle {
    int wheels = 4;

    void honk() {
        System.out.println(brand + " says: Beep Beep!");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Tesla";
        myCar.speed = 120;

        myCar.start();   // inherited method
        myCar.honk();    // child’s own method
        myCar.stop();    // inherited method

        System.out.println("Wheels: " + myCar.wheels);
    }
}
