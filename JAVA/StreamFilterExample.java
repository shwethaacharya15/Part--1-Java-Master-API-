package JAVA;

import java.util.*;
import java.util.stream.Collectors;

public class StreamFilterExample {
    public static void main(String[] args) {
        List<String> testStatuses = Arrays.asList("PASS", "FAIL", "PASS", "SKIP", "FAIL", "PASS");

        // Filter passed test cases
        List<String> passed = testStatuses.stream()
                .filter(status -> status.equals("PASS"))
                .collect(Collectors.toList());

        System.out.println("Passed test cases: " + passed);
    }
}
