package BankSystem;

public class Account {
    private double balance;
    public Account(double balance){
        this.balance=balance;
    }
    public void deposit(double deposit) {
        balance=balance+deposit;
        System.out.println("The deposited amount is "+deposit);
    }
    public void withdraw(double withdraw){
        balance=balance+withdraw;
        System.out.println("The withdrawn amount is "+withdraw);

    }
}
