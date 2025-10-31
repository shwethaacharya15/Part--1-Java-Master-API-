package JAVA;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {

        // 1. Add elements
        List<String> names = new ArrayList<>();
        names.add("Shwetha");
        names.add("Sourav");
        names.add("Neetha");
        names.add("Shwetha"); // duplicate allowed

        // 2. Display all
        System.out.println("All names: " + names);

        // 3. Access element by index
        System.out.println("Name at index 1: " + names.get(1));

        // 4. Modify an element
        names.set(2, "Rahul");
        System.out.println("After modification: " + names);

        // 5. Remove element
        names.remove("Shwetha"); // removes first occurrence
        System.out.println("After removing Shwetha: " + names);

        // 6. Iterate using for-each
        System.out.println("\nIterating using for-each loop:");
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        // 7. Check if element exists
        System.out.println("\nContains 'Rahul'? " + names.contains("Rahul"));

        // 8. Size of list
        System.out.println("Total names: " + names.size());
    }
}
