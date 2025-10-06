


public class AirStrategy implements ShippingStrategy {

    private static final double COST_PER_KG = 12.00;
    private static final double MIN_FEE = 80.00;

    @Override
    public double calculate(Shipment shipment) {
        double w = shipment.getWeightKg();

        if (w <= 0) {
            throw new IllegalArgumentException("Transporte aéreo exige peso (kg) > 0.");
        }

        double base = w * COST_PER_KG;
        return Math.max(base, MIN_FEE);
    }
}
