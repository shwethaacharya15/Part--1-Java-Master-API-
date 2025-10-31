package JAVA;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {

        // 1. Create a HashMap
        Map<Integer, String> accounts = new HashMap<>();

        // 2. Add key-value pairs
        accounts.put(1001, "Shwetha");
        accounts.put(1002, "Arjun");
        accounts.put(1003, "Sneha");

        // 3. Display all entries
        System.out.println("All Accounts: " + accounts);

        // 4. Access value by key
        System.out.println("Account 1002 belongs to: " + accounts.get(1002));

        // 5. Modify a value
        accounts.put(1003, "Rahul"); // replaces old value for key 1003
        System.out.println("After modifying: " + accounts);

        // 6. Remove by key
        accounts.remove(1001);
        System.out.println("After removing 1001: " + accounts);

        // 7. Check existence
        System.out.println("Contains key 1002? " + accounts.containsKey(1002));
        System.out.println("Contains value 'Rahul'? " + accounts.containsValue("Rahul"));

        // 8. Iterate through map
        System.out.println("\nIterating key-value pairs:");
        for (Map.Entry<Integer, String> entry : accounts.entrySet()) {
            System.out.println("AccountID: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        // 9. Size of map
        System.out.println("\nTotal Accounts: " + accounts.size());
    }
}
