package JAVA;

import java.util.*;

public class MapQAExample {
    public static void main(String[] args) {
        Map<String, String> testData = new HashMap<>();

        testData.put("username", "qa_user");
        testData.put("password", "Test@123");
        testData.put("url", "https://testportal.com");
        testData.put("browser", "chrome");

        System.out.println("Test Data:");
        for (Map.Entry<String, String> entry : testData.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // Access specific data
        System.out.println("\nBrowser in use: " + testData.get("browser"));
    }
}
