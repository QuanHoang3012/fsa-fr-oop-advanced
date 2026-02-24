package assignment1.payment;

/**
 * PayPal payment processor.
 * Charges 2.5% processing fee.
 */
public class PayPalProcessor implements PaymentProcessor {
    
    private static final double FEE_RATE = 0.025;
    private static final double SUCCESS_RATE = 0.95;

    @Override
    public String getPaymentMethodName() {
        return "PAYPAL";
    }

    @Override
    public double calculateTotalWithFees(double amount) {
        return amount * (1 + FEE_RATE);
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Redirecting to PayPal for $" + String.format("%.2f", amount) + "...");
        // Simulate 95% success rate
        return Math.random() > (1 - SUCCESS_RATE);
    }
}
