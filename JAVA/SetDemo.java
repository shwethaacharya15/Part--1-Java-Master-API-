package JAVA;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {

        // 1. Create a HashSet
        Set<String> cities = new HashSet<>();

        // 2. Add elements (duplicates will be ignored)
        cities.add("Bangalore");
        cities.add("Chennai");
        cities.add("Mumbai");
        cities.add("Bangalore"); // duplicate - ignored

        // 3. Display all elements
        System.out.println("Cities: " + cities);

        // 4. Check for existence
        System.out.println("Contains Mumbai? " + cities.contains("Mumbai"));

        // 5. Remove element
        cities.remove("Chennai");
        System.out.println("After removing Chennai: " + cities);

        // 6. Size of set
        System.out.println("Total cities: " + cities.size());

        // 7. Iterate through set
        System.out.println("\nIterating using for-each loop:");
        for (String city : cities) {
            System.out.println("City: " + city);
        }
    }
}
