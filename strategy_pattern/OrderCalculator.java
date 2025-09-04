package strategy_pattern;
import Models.Order;

/**
 * A calculator class that applies discount strategies to orders.
 * This class acts as the context in the Strategy pattern.
 */
public class OrderCalculator {
    /**
     * Calculates the final price of an order after applying a discount strategy.
     *
     * @param order    The order to calculate the price for
     * @param strategy The discount strategy to apply
     * @return The final price after applying the discount
     */
    public double calculateFinalPrice(Order order, DiscountStrategy strategy) {
        return strategy.applyDiscount(order);
    }
}