package decorator_pattern;
import factory_pattern.Shipment;

abstract class ShipmentDecorator implements Shipment {
    protected Shipment wrappedShipment;
    public ShipmentDecorator(Shipment shipment) {
        this.wrappedShipment = shipment;
    }
    
}
