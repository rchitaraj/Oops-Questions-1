package Encapsulation;
public class BankAccount {
    private int accountNumber;
    private double balance;
    BankAccount(int accountNumber,double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(double amount) {
        balance=balance+amount;
        System.out.println("Deposited amount is "+balance);
    }
    public void withdraw(double amount) {
        balance=balance-amount;
        System.out.println("Withdraw amount is "+balance );
    }

public double getBalance() {
        return balance;
    }
}

