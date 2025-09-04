package Models;

/**
 * Represents a product in the system.
 */
public class Product {
    private final String id;
    private final String name;
    private final double price;

    /**
     * Creates a new Product instance.
     *
     * @param id    The unique identifier for the product
     * @param name  The name of the product
     * @param price The price of the product
     */
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /**
     * Gets the product's price.
     *
     * @return The price of the product
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the product's name.
     *
     * @return The name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the product's ID.
     *
     * @return The unique identifier of the product
     */
    public String getId() {
        return id;
    }
}