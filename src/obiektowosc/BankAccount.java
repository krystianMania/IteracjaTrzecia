package obiektowosc;

public class BankAccount {

    public double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double money) {
        balance += money;
    }

    public void withdraw(double money) {
        if (balance >= money) {
            balance -= money;
        } else {
            System.out.println("za malo pieniedzy na koncie");
        }
    }

    public void showBalance() {
        System.out.println("Balance right now: " + balance);
    }
}
