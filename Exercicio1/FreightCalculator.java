


public class FreightCalculator {

    private ShippingStrategy strategy;

    public FreightCalculator(ShippingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy não pode ser nula.");
        }
        this.strategy = strategy;
    }

    public void setStrategy(ShippingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy não pode ser nula.");
        }
        this.strategy = strategy;
    }

    public double calculate(Shipment shipment) {
        return strategy.calculate(shipment);
    }
}
