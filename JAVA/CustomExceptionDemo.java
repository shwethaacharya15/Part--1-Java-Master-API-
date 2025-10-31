package JAVA;

// Step 1: Create your own exception class
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Withdraw method that throws a custom exception
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Withdrawal failed! Not enough balance.");
        }
        balance -= amount;
        System.out.println(" Withdrawal successful! Remaining balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);

        try {
            acc.withdraw(500);   // valid
            acc.withdraw(800);   // will throw custom exception
        } 
        catch (InsufficientBalanceException e) {
            System.out.println(" Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues after handling custom exception...");
    }
}
