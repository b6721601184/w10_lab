package factory_pattern;

public class ShipmentFactory {
    public Shipment createShipment(String type) {
        return switch (type.toLowerCase()) {
            case "standard" -> new StandardShipment(5.0);
            case "express" -> new ExpressShipment(15.0);
            default -> throw new IllegalArgumentException("Unknown shipment type: " + type);
        };
    }
}
