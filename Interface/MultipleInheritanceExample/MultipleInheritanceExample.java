public class MultipleInheritanceExample{
    public static void main(String[] args) {
        SmartAccount obj = new SmartAccount(10000);

        obj.deposit(2000);
        obj.applyLoan(5000);
    }
}

interface AccountOperations{
    void deposit(double amount);
}
interface LoanOperations{
    void applyLoan(double amount);
}

class SmartAccount implements AccountOperations, LoanOperations {
    double balance;

    public SmartAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited amount: "+amount+",  \nNew Balance: "+balance);
    }

    @Override
    public void applyLoan(double amount) {
        balance += amount;
        System.out.println("Deposited Loan amount: "+amount+",  \nNew Balance: "+balance);
    }
}