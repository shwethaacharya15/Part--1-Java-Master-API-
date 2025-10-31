package JAVA;
class Account {
    private String accountHolder;
    private double balance;

    // Getter and Setter (Controlled Access)
    public void setAccountHolder(String name) {
        accountHolder = name;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited. New balance: " + balance);
        } else {
            System.out.println(" Invalid deposit amount");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Account acc = new Account();
        acc.setAccountHolder("Shwetha");

        acc.deposit(1000);
        acc.deposit(-300); // should fail validation

        System.out.println(acc.getAccountHolder() + "'s final balance: " + acc.getBalance());
    }
}
