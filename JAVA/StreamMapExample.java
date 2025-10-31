package JAVA;

import java.util.*;
import java.util.stream.Collectors;

public class StreamMapExample {
    public static void main(String[] args) {
        List<String> testNames = Arrays.asList("loginTest", "signupTest", "paymentTest");

        // Convert all test names to uppercase
        List<String> upperTests = testNames.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Uppercase Test Names: " + upperTests);
    }
}
