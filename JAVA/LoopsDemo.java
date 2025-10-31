package JAVA;

public class LoopsDemo {
    public static void main(String[] args) {

        // 1. For loop - fixed number of iterations
        System.out.println("== For Loop ==");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // 2. While loop - runs while condition is true
        System.out.println("\n== While Loop ==");
        int j = 1;
        while (j <= 5) {
            System.out.println("Count: " + j);
            j++;
        }

        // 3. Do-While loop - executes at least once
        System.out.println("\n== Do-While Loop ==");
        int k = 1;
        do {
            System.out.println("Count: " + k);
            k++;
        } while (k <= 5);

        // 4. For-Each loop - used for arrays or collections
        System.out.println("\n== For-Each Loop ==");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }
    }
}
