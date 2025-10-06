


public class MaritimeStrategy implements ShippingStrategy {

    private static final double COST_PER_M3 = 150.00;
    private static final double DISTANCE_FACTOR_PER_KM_PER_EQUIV = 0.40; 
    private static final double EQUIVALENT_M3 = 10.0;
    private static final double MIN_FEE = 200.00;

    @Override
    public double calculate(Shipment shipment) {
        double v = shipment.getVolumeM3();
        double d = shipment.getDistanceKm(); 

        if (v <= 0) {
            throw new IllegalArgumentException("Transporte marítimo exige volume (m³) > 0.");
        }
        if (d < 0) {
            throw new IllegalArgumentException("Distância (km) não pode ser negativa.");
        }

        double base = v * COST_PER_M3;
        double distanceFactor = (d * DISTANCE_FACTOR_PER_KM_PER_EQUIV) * (v / EQUIVALENT_M3);
        double total = base + distanceFactor;

        return Math.max(total, MIN_FEE);
    }
}
