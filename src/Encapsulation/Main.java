package Encapsulation;
public class Main {
    public static void main(String[] args) {
        BankAccount obj1=new BankAccount(12345678,26900);
        obj1.deposit(1000);
        obj1.withdraw(2000);
        obj1.getBalance();
    }
}
