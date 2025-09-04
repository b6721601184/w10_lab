package observer_pattern;

public class InventoryService implements OrderObserver {
    @Override
    public void update(Models.Order order) {
        System.out.println("InventoryService: Updating inventory for order " + order.orderId());
        // Logic to update inventory based on the order
    }
    
}
