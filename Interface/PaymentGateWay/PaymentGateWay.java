
import java.util.Scanner;

public class PaymentGateWay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Payment Method: 1. Credit Card  2. UPI  3. Net Banking");
        int choice = scanner.nextInt();

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();

        Payment payment;

        switch (choice) {
            case 1:
                System.out.print("Enter Credit Card Number: ");
                String cardNumber = scanner.next();
                payment = new CreditCardPayment(cardNumber);
                break;

            case 2:
                System.out.print("Enter UPI ID: ");
                String upiId = scanner.nextLine();
                payment = new UpiPayment(upiId);
                break;

            case 3:
                System.out.print("Enter Net Banking User ID: ");
                String userId = scanner.nextLine();
                payment = new NetBankingPayment(userId);
                break;

            default:
                System.out.println("Invalid choice!");
                scanner.close();
                return; // Exit safely
        }

        PaymentService service = new PaymentService(payment);
        service.executePayment(amount);

        scanner.close();
    }
}

interface Payment {

    abstract void paymentProcess(double amount);

    abstract void generateRecipt();
}

class CreditCardPayment implements  Payment {

    private final String creditCardNumber;

    public CreditCardPayment(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    @Override
    public void paymentProcess(double amount) {
        System.out.println("Payment of Rs." + amount + " is being processed for " + creditCardNumber);
    }

    @Override
    public void generateRecipt() {
        System.out.println("Credit card Recipt generated");
    }

}

class UpiPayment implements Payment {

    private final String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void paymentProcess(double amount) {
        System.out.println("Payment of Rs." + amount + " is being processed for UPI ID" + upiId);
    }

    @Override
    public void generateRecipt() {
        System.out.println("UPI Recipt generated");
    }

}

class NetBankingPayment implements Payment {

    private final String netBankingId;

    public NetBankingPayment(String netBankingId) {
        this.netBankingId = netBankingId;
    }

    @Override
    public void paymentProcess(double amount) {
        System.out.println("Payment of Rs." + amount + " is being processed for ID" + netBankingId);
    }

    @Override
    public void generateRecipt() {
        System.out.println("Net Banking Recipt generated");
    }

}

// service that uses abstraction, controlled logic, reusability, clean code.
class PaymentService {

    private final Payment payment;

    public PaymentService(Payment payment) {
        this.payment = payment;
    }

    public void executePayment(double amount) {
        payment.paymentProcess(amount);
        payment.generateRecipt();
    }
}
