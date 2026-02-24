package assignment1.payment;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory for creating payment processors.
 * Centralizes payment processor selection logic.
 */
public class PaymentProcessorFactory {
    
    private final Map<String, PaymentProcessor> processors;

    public PaymentProcessorFactory() {
        this.processors = new HashMap<>();
        
        // Register default payment processors
        registerProcessor(new CreditCardProcessor());
        registerProcessor(new PayPalProcessor());
        registerProcessor(new BankTransferProcessor());
    }

    /**
     * Registers a new payment processor.
     * Allows runtime extension of payment methods.
     * 
     * @param processor the payment processor to register
     */
    public final void registerProcessor(PaymentProcessor processor) {
        processors.put(processor.getPaymentMethodName(), processor);
    }

    /**
     * Gets a payment processor by method name.
     * 
     * @param paymentMethod the payment method name
     * @return the payment processor, or null if not found
     */
    public PaymentProcessor getProcessor(String paymentMethod) {
        return processors.get(paymentMethod);
    }

    /**
     * Checks if a payment method is supported.
     * 
     * @param paymentMethod the payment method to check
     * @return true if the method is supported
     */
    public boolean isSupported(String paymentMethod) {
        return processors.containsKey(paymentMethod);
    }
}
