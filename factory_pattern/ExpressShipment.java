package factory_pattern;

public class ExpressShipment implements Shipment {
    private final double cost;

    public ExpressShipment(double cost) {
        this.cost = cost;
    }

    @Override
    public String getInfo() {
        return "Express Shipment";
    }

    @Override
    public double getCost() {
        return cost;
    }
    
}
