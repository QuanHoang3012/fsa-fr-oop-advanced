package assignment1.payment;

/**
 * Bank transfer payment processor.
 * No processing fee.
 */
public class BankTransferProcessor implements PaymentProcessor {

    @Override
    public String getPaymentMethodName() {
        return "BANK_TRANSFER";
    }

    @Override
    public double calculateTotalWithFees(double amount) {
        return amount; // No fee for bank transfer
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Waiting for bank transfer confirmation of $" + String.format("%.2f", amount) + "...");
        // Bank transfers always succeed (manual verification later)
        return true;
    }
}
