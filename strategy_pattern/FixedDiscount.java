package strategy_pattern;
import Models.Order;

public class FixedDiscount implements DiscountStrategy {
    private final double discountAmount;

    public FixedDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double applyDiscount(Order order) {
        double total = order.products().stream().mapToDouble(p -> p.getPrice()).sum();
        return Math.max(0, total - discountAmount);
    }
}
