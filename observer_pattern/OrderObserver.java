package observer_pattern;
import Models.Order;

public interface OrderObserver {
    void update(Order order);
}
