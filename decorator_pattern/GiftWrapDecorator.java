package decorator_pattern;
import factory_pattern.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator {
    public GiftWrapDecorator(Shipment shipment) {
        super(shipment);
    }

    @Override
    public String getInfo() {
        return wrappedShipment.getInfo() + " + Gift Wrap";
    }

    @Override
    public double getCost() {
        return wrappedShipment.getCost() + 5.0; // Additional cost for gift wrap
    }
    
}
