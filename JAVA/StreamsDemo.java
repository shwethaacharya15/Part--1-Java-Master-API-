package JAVA;

import java.util.*;
import java.util.stream.Collectors;

public class StreamsDemo {
    public static void main(String[] args) {

        // 1. Create a list
        List<String> names = Arrays.asList("Shwetha", "Arjun", "Sneha", "Rahul", "Sonia");

        // 2. Filter names starting with 'S'
        List<String> sNames = names.stream()
                .filter(n -> n.startsWith("S"))
                .collect(Collectors.toList());
        System.out.println("Names starting with S: " + sNames);

        // 3. Map transformation — convert all to uppercase
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase names: " + upper);

        // 4. Sort alphabetically
        List<String> sorted = names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted names: " + sorted);

        // 5. Count names with length > 5
        long count = names.stream()
                .filter(n -> n.length() > 5)
                .count();
        System.out.println("Names longer than 5 chars: " + count);

        // 6. Any match?
        boolean hasSneha = names.stream()
                .anyMatch(n -> n.equalsIgnoreCase("Sneha"));
        System.out.println("Contains Sneha? " + hasSneha);

        // 7. Convert to Set to remove duplicates
        Set<String> unique = names.stream()
                .collect(Collectors.toSet());
        System.out.println("Unique names: " + unique);

        // 8. Stream from Map example
        Map<Integer, String> emp = new HashMap<>();
        emp.put(101, "Shwetha");
        emp.put(102, "Arjun");
        emp.put(103, "Sneha");

        emp.entrySet().stream()
                .filter(e -> e.getValue().startsWith("S"))
                .forEach(e -> System.out.println("EmpID: " + e.getKey() + ", Name: " + e.getValue()));
    }
}
