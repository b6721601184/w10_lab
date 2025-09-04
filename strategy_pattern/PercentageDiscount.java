package strategy_pattern;
import Models.Order;

public class PercentageDiscount implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(Order order) {
        double total = order.products().stream().mapToDouble(p -> p.getPrice()).sum();
        return total * (1 - percentage / 100);
    }
}
