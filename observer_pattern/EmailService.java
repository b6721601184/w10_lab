package observer_pattern;

public class EmailService implements OrderObserver {
    @Override
    public void update(Models.Order order) {
        System.out.println("EmailService: Sending email for order " + order.orderId());
        // Logic to send email based on the order
    }
    
}
