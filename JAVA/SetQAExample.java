package JAVA;

import java.util.*;

public class SetQAExample {
    public static void main(String[] args) {
        List<String> dropdownValues = Arrays.asList("Pass", "Fail", "Pending", "Pass", "Fail");

        Set<String> uniqueValues = new HashSet<>(dropdownValues);

        if (dropdownValues.size() == uniqueValues.size()) {
            System.out.println(" All dropdown values are unique!");
        } else {
            System.out.println(" Duplicate values found!");
        }

        System.out.println("Unique dropdown options: " + uniqueValues);
    }
}
