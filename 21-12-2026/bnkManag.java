
abstract class BankAccount {

    static final double MIN_BALANCE = 1000;

    final long accountNumber;
    private double balance;

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    double getBalance() {
        return balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(long number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (getBalance() - amount >= MIN_BALANCE) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(long number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (getBalance() >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class bnkManag {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(101, 5000);

        CurrentAccount c = new CurrentAccount(102, 5000);

        System.out.println("Savings Account");
        s.deposit(1000);
        s.withdraw(4500);
        s.displayBalance();

        System.out.println("\nCurrent Account");
        c.deposit(1000);
        c.withdraw(5500);
        c.displayBalance();
    }
}
