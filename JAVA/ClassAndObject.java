package JAVA;
class Car {
    // Properties (Variables)
    String color;
    String brand;
    int speed;

    // Method (Behavior)
    void startEngine() {
        System.out.println(brand + " engine started.");
    }

    void accelerate() {
        speed += 10;
        System.out.println(brand + " is now running at " + speed + " km/h.");
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        // Creating Objects (Instances of Car)
        Car car1 = new Car();
        car1.brand = "Tesla";
        car1.color = "Red";
        car1.speed = 0;

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.color = "Blue";
        car2.speed = 20;

        // Calling methods using objects
        car1.startEngine();
        car1.accelerate();

        car2.startEngine();
        car2.accelerate();
    }
}
