package factory_pattern;

public class StandardShipment implements Shipment {
    private final double cost;

    public StandardShipment(double cost) {
        this.cost = cost;
    }

    @Override
    public String getInfo() {
        return "Standard Shipment";
    }

    @Override
    public double getCost() {
        return cost;
    }
    
}
