package Models;
import java.util.List;

/**
 * Represents an order in the system.
 * Contains information about the order ID, products, and customer email.
 *
 * @param orderId       The unique identifier for the order
 * @param products      The list of products in the order
 * @param customerEmail The email address of the customer
 */
public record Order(String orderId, List<Product> products, String customerEmail) {
    /**
     * Calculates the total price of all products in the order.
     *
     * @return The sum of all product prices in the order
     */
    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}
