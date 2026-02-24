package assignment1.discount;

import assignment1.model.Product;

/**
 * Default discount strategy - no discount applied.
 * Used as fallback when no other discount applies.
 */
public class NoDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(Product product, double originalPrice) {
        return originalPrice;
    }

    @Override
    public boolean appliesTo(Product product) {
        return true; // Acts as default fallback
    }
}
