import Models.*;
import decorator_pattern.*;
import factory_pattern.*;
import java.util.List;
import observer_pattern.*;
import strategy_pattern.*;

public class TestRunner {
    public static void main(String[] args) {
        // --- Setup: sample data ---
        Product p1 = new Product("P-001", "Notebook", 120.0);
        Product p2 = new Product("P-002", "Pen Set", 80.0);
        Product p3 = new Product("P-003", "Mug", 150.0);

        Order order = new Order(
                "ORD-001",
                List.of(p1, p2, p3),
                "customer@example.com"
        );

        System.out.println("=== ORDER CREATED ===");
        System.out.println("Order ID: " + order.orderId());
        System.out.println("Customer: " + order.customerEmail());
        System.out.println("Items: " + order.products().size());
        System.out.println("Order total (no discount): " + order.getTotalPrice());
        System.out.println();

        // --- Pricing (Strategy) ---
        OrderCalculator calculator = new OrderCalculator();

        // NOTE: If your PercentageDiscount expects 10.0 for 10%, this works.
        // If you implemented it as 0.10 for 10%, change 10.0 to 0.10.
        DiscountStrategy tenPercent = new PercentageDiscount(10); 
        DiscountStrategy minus100  = new FixedDiscount(100.0);

        double priceWithTenPercent = calculator.calculateFinalPrice(order, tenPercent);
        double priceWithMinus100   = calculator.calculateFinalPrice(order, minus100);

        System.out.println("=== PRICING ===");
        System.out.println("Final price (10% off): " + priceWithTenPercent);
        System.out.println("Final price (100 baht off): " + priceWithMinus100);

        double finalPriceAfterDiscount = priceWithTenPercent;
        System.out.println("Chosen final price: " + finalPriceAfterDiscount);
        System.out.println();

        // --- Shipment Creation (Factory) ---
        ShipmentFactory factory = new ShipmentFactory();
        Shipment shipment = factory.createShipment("STANDARD"); // or "EXPRESS"
        System.out.println("=== SHIPMENT (BASE) ===");
        System.out.println("Type: " + shipment.getInfo());
        System.out.println("Cost: " + shipment.getCost());
        System.out.println();

        // --- Add Extra Services (Decorator) ---
        Shipment wrapped = new GiftWrapDecorator(shipment);

        // NOTE: Many implementations of InsuranceDecorator need the Order (to compute 10% of total)
        // If yours instead takes a double, pass order.getTotalPrice() or finalPriceAfterDiscount per your spec.
        Shipment insured = new InsuranceDecorator(wrapped); // Pass only the wrapped shipment as required by the constructor

        System.out.println("=== SHIPMENT (WITH DECORATORS) ===");
        System.out.println("Info: " + insured.getInfo());  // Expect: "Standard Delivery + Gift Wrapped + Insurance"
        double shipmentCostWithExtras = insured.getCost();
        System.out.println("Cost with extras: " + shipmentCostWithExtras);
        System.out.println();

        // --- Print Summary ---
        double grandTotal = finalPriceAfterDiscount + shipmentCostWithExtras;
        System.out.println("=== SUMMARY ===");
        System.out.println("Order ID: " + order.orderId());
        System.out.println("Products total (no discount): " + order.getTotalPrice());
        System.out.println("Chosen discount result: " + finalPriceAfterDiscount);
        System.out.println("Shipment details: " + insured.getInfo());
        System.out.println("Shipment cost (with extras): " + shipmentCostWithExtras);
        System.out.println("TOTAL DUE: " + grandTotal);
        System.out.println();

        // --- Notifications (Observer) ---
        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.register(new InventoryService());
        orderProcessor.register(new EmailService());

        System.out.println("=== CONFIRM ORDER & NOTIFY OBSERVERS ===");
        orderProcessor.processOrder(order); // Expect prints from InventoryService and EmailService
    }
}
