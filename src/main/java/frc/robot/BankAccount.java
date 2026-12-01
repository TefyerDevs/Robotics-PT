package frc.robot;

import lombok.Getter;
import lombok.Setter;

@Getter
public class BankAccount {
    private double balance;
    private String accountHolder;

    public BankAccount(double balance, String accountHolder) {
        this.balance = balance;
        this.accountHolder = accountHolder;
    }

    public BankAccount() {
        this(0.0, "Unknown");
    }

    public BankAccount setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
        return this;
    }

    public BankAccount setBalance(double balance) {
        if(balance < 0)
            throw new IllegalArgumentException("Balance cannot be negative.");

        this.balance = balance;
        return this;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0, "John Doe");
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: $" + account.getBalance());

        account.setBalance(1500.0);
        System.out.println("Updated Balance: $" + account.getBalance());

    }
}
