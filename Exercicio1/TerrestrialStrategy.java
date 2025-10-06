

public class TerrestrialStrategy implements ShippingStrategy {

    private static final double COST_PER_KM = 2.50;
    private static final double WEIGHT_SURCHARGE_PER_KG_PER_100KM = 0.03;
    private static final double MIN_FEE = 30.0;

    @Override
    public double calculate(Shipment shipment) {
        double d = shipment.getDistanceKm();
        double w = shipment.getWeightKg();

        if (d <= 0) {
            throw new IllegalArgumentException("Transporte terrestre exige distância (km) > 0.");
        }
        if (w <= 0) {
            throw new IllegalArgumentException("Transporte terrestre exige peso (kg) > 0.");
        }

        double base = d * COST_PER_KM;
        double weightSurcharge = w * WEIGHT_SURCHARGE_PER_KG_PER_100KM * (d / 100.0);
        double total = base + weightSurcharge;

        return Math.max(total, MIN_FEE);
    }
}
