package JAVA;

import java.io.*;
import java.util.*;

public class ReadFileExample {
    public static void main(String[] args) {
        try {
            File file = new File("testdata.txt");
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        }
    }
}
