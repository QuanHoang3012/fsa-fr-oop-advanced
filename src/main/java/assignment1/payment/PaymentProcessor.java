package assignment1.payment;

/**
 * Strategy interface for payment processing.
 * Follows Open/Closed Principle - add new payment methods without modifying existing code.
 */
public interface PaymentProcessor {
    
    /**
     * Gets the name of this payment method.
     * 
     * @return the payment method name
     */
    String getPaymentMethodName();
    
    /**
     * Calculates the total amount including any fees.
     * 
     * @param amount the original amount
     * @return the amount with fees applied
     */
    double calculateTotalWithFees(double amount);
    
    /**
     * Processes the payment.
     * 
     * @param amount the amount to charge
     * @return true if payment was successful, false otherwise
     */
    boolean processPayment(double amount);
}
