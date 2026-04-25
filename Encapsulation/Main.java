
public class Main {

    public static void main(String[] args) {
        BankAccount acc = new BankAccount(10_000, "Harry Tek");

        System.out.println(acc.getBalance());
        System.out.println(acc.getAccountHolderName());
        acc.deposit(2000);
        acc.withdraw(1000);
    }
}

class BankAccount {

    private double balance;
    private String accountHolderName;

    public BankAccount(double balance, String accountHolderName) {
        this.balance = balance;
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", Current Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            balance -= amount;
            System.out.println("Withdraw: " + amount + ", Current Balance: " + balance);
        }
    }

}
