package JAVA;

import java.io.*;
import java.util.*;

//  BankAccount class - Encapsulates account details
class BankAccount implements Serializable {
    private int accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Getters & Setters
    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public void setHolderName(String name) { this.holderName = name; }
    public void deposit(double amount) { this.balance += amount; }
    public void withdraw(double amount) { 
        if (amount <= balance) balance -= amount; 
        else System.out.println(" Insufficient balance!");
    }

    @Override
    public String toString() {
        return "AccountNumber: " + accountNumber +
                ", Name: " + holderName +
                ", Balance: ₹" + balance;
    }
}

//  FileManager class - Handles saving/loading data
class FileManager {
    private static final String FILE_NAME = "accounts.txt";

    public static void saveAccounts(Map<Integer, BankAccount> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
            System.out.println(" Accounts saved successfully!");
        } catch (IOException e) {
            System.out.println(" Error saving accounts: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<Integer, BankAccount> loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Map<Integer, BankAccount>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println(" No previous data found, starting fresh...");
            return new HashMap<>();
        } catch (Exception e) {
            System.out.println(" Error loading accounts: " + e.getMessage());
            return new HashMap<>();
        }
    }
}

//  BankOperations class - Contains CRUD logic
class BankOperations {
    private Map<Integer, BankAccount> accounts;

    public BankOperations() {
        accounts = FileManager.loadAccounts();
    }

    public void createAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }
        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        BankAccount account = new BankAccount(accNo, name, balance);
        accounts.put(accNo, account);
        System.out.println(" Account created successfully!");
    }

    public void viewAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        BankAccount acc = accounts.get(accNo);
        if (acc != null) System.out.println(acc);
        else System.out.println(" Account not found!");
    }

    public void updateAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        BankAccount acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println(" Account not found!");
            return;
        }

        System.out.println("1. Deposit\n2. Withdraw");
        int choice = sc.nextInt();
        System.out.print("Enter Amount: ");
        double amt = sc.nextDouble();
        if (choice == 1) acc.deposit(amt);
        else if (choice == 2) acc.withdraw(amt);
        else System.out.println(" Invalid choice");
    }

    public void deleteAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        if (accounts.remove(accNo) != null)
            System.out.println(" Account deleted successfully!");
        else
            System.out.println(" Account not found!");
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println(" No accounts to display.");
        } else {
            System.out.println("----- All Accounts -----");
            for (BankAccount acc : accounts.values()) {
                System.out.println(acc);
            }
        }
    }

    public void saveAndExit() {
        FileManager.saveAccounts(accounts);
        System.out.println("Exiting... Bye!");
    }
}

//  Main class - Entry point
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankOperations bank = new BankOperations();
        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Update Account");
            System.out.println("4. Delete Account");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Save & Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

          switch (choice) {
    case 1:
        bank.createAccount(sc);
        break;

    case 2:
        bank.viewAccount(sc);
        break;

    case 3:
        bank.updateAccount(sc);
        break;

    case 4:
        bank.deleteAccount(sc);
        break;

    case 5:
        bank.showAllAccounts();
        break;

    case 6:
        bank.saveAndExit();
        break;

    default:
        System.out.println(" Invalid choice! Try again.");
        break;
}

        } while (choice != 6);

        sc.close();
    }
}
