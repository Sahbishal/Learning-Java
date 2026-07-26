package Practice;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void updateBalance(double amount) {
        this.balance += amount;
    }

    public double getBalance() {
        return this.balance;
    }

    public double calculateInterest(double interestRate) {
        return this.balance * interestRate;
    }
}

public class prac2 {
    public static void main(String[] args) {
        // BankAccount example
        BankAccount account = new BankAccount(1000);
        account.updateBalance(200);  // Increases balance by 200
        System.out.println("Balance: " + account.getBalance());

        // Interest calculation
        double interestRate = 0.05;
        double interestEarned = account.calculateInterest(interestRate);
        System.out.println("Interest Earned: " + interestEarned);
    }
}
