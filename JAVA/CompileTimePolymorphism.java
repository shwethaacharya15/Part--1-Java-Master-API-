package JAVA;


class Calculator {
    // Same method name, different parameter types
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    String add(String a, String b) {
        return a + b;
    }
}

public class CompileTimePolymorphism {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(2, 3));          // int + int
        System.out.println(calc.add(2.5, 3.7));      // double + double
        System.out.println(calc.add("QA ", "Tester")); // string + string
    }
}
