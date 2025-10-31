package JAVA;

import java.util.*;

public class ListQAExample {
    public static void main(String[] args) {
        List<String> testSteps = new ArrayList<>();

        testSteps.add("Open Browser");
        testSteps.add("Navigate to Login Page");
        testSteps.add("Enter Credentials");
        testSteps.add("Click Login Button");
        testSteps.add("Verify Dashboard Loaded");

        System.out.println("Test Steps in Order:");
        for (int i = 0; i < testSteps.size(); i++) {
            System.out.println((i + 1) + ". " + testSteps.get(i));
        }
    }
}
