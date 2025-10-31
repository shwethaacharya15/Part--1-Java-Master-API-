package JAVA;

// Abstract class
abstract class Payment {
    abstract void makePayment(); // abstract method - no body

    void showWelcomeMessage() { // normal method
        System.out.println("Welcome to Payment Portal ");
    }
}

// Concrete subclass
class CreditCardPayment extends Payment {
    @Override
    void makePayment() {
        System.out.println("Payment done using Credit Card ");
    }
}

// Another concrete subclass
class UpiPayment extends Payment {
    @Override
    void makePayment() {
        System.out.println("Payment done using UPI ");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        Payment p2 = new UpiPayment();

        p1.showWelcomeMessage();
        p1.makePayment();

        p2.showWelcomeMessage();
        p2.makePayment();
    }
}
