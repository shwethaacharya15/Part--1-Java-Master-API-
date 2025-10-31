package JAVA;

import java.util.*;
import java.util.stream.Collectors;

public class StreamComboExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Shwetha", "Arjun", "Sneha", "Rahul", "Sonia", "Sam");

        // Get names starting with 'S' and sort alphabetically
        List<String> result = names.stream()
                .filter(n -> n.startsWith("S"))
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Names starting with S: " + result);
    }
}
