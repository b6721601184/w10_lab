package decorator_pattern;
import factory_pattern.Shipment;

public class InsuranceDecorator extends ShipmentDecorator {
    public InsuranceDecorator(Shipment shipment) {
        super(shipment);
    }

    @Override
    public String getInfo() {
        return wrappedShipment.getInfo() + " + Insurance";
    }

    @Override
    public double getCost() {
        return wrappedShipment.getCost() + 10.0; // Additional cost for insurance
    }
    
}
