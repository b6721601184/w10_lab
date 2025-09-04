package strategy_pattern;
import Models.Order;

/**
 * Interface defining the contract for different discount strategies.
 * Part of the Strategy pattern implementation for order discounts.
 */
public interface DiscountStrategy {
    /**
     * Applies a discount to the given order.
     *
     * @param order The order to apply the discount to
     * @return The final price after applying the discount
     */
    double applyDiscount(Order order);
}
