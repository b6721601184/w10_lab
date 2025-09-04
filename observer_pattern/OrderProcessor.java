package observer_pattern;
import java.util.ArrayList;

public class OrderProcessor {
    ArrayList<OrderObserver> observers = new ArrayList<>();

    public void register(OrderObserver observer) {
        observers.add(observer);
    }

    public void unregister(OrderObserver observer) {
        observers.remove(observer);
    }

    public void processOrder(Models.Order order) {
        System.out.println("Processing order " + order.orderId());
        
        System.out.println("--- Notifying Observers ---");
        for (OrderObserver observer : observers) {
            observer.update(order);
        }
        System.out.println("--------------------------");
    }

}
