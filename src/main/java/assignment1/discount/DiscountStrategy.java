package assignment1.discount;

import assignment1.model.Product;

/**
 * Strategy interface for discount calculation.
 * Follows Open/Closed Principle - add new discounts without modifying existing code.
 */
public interface DiscountStrategy {
    
    /**
     * Applies discount to a product and returns the discounted price.
     * 
     * @param product the product to apply discount to
     * @param originalPrice the original price before discount
     * @return the price after discount is applied
     */
    double applyDiscount(Product product, double originalPrice);
    
    /**
     * Checks if this discount strategy applies to the given product.
     * 
     * @param product the product to check
     * @return true if this discount applies to the product
     */
    boolean appliesTo(Product product);
}
