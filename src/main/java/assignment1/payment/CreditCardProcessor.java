package assignment1.payment;

/**
 * Credit card payment processor.
 * Charges 3% processing fee.
 */
public class CreditCardProcessor implements PaymentProcessor {
    
    private static final double FEE_RATE = 0.03;
    private static final double SUCCESS_RATE = 0.90;

    @Override
    public String getPaymentMethodName() {
        return "CREDIT_CARD";
    }

    @Override
    public double calculateTotalWithFees(double amount) {
        return amount * (1 + FEE_RATE);
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + String.format("%.2f", amount) + "...");
        // Simulate 90% success rate
        return Math.random() > (1 - SUCCESS_RATE);
    }
}
