package JAVA;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("output.txt");
            writer.write("Test Case 001: PASS\n");
            writer.write("Test Case 002: FAIL\n");
            writer.close();
            System.out.println("Successfully wrote to file!");
        } catch (IOException e) {
            System.out.println("Error while writing to file!");
        }
    }
}
