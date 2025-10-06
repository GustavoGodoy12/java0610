

import java.util.Objects;

public class Shipment {

    private final double distanceKm; 
    private final double weightKg;   
    private final double volumeM3;  

    private Shipment(Builder b) {
        this.distanceKm = b.distanceKm;
        this.weightKg   = b.weightKg;
        this.volumeM3   = b.volumeM3;
        validateNonNegative();
    }

    private void validateNonNegative() {
        if (distanceKm < 0 || weightKg < 0 || volumeM3 < 0) {
            throw new IllegalArgumentException("Valores de distância, peso e volume não podem ser negativos.");
        }
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getVolumeM3() {
        return volumeM3;
    }

    @Override
    public String toString() {
        return "Shipment{" +
                "distanceKm=" + distanceKm +
                ", weightKg=" + weightKg +
                ", volumeM3=" + volumeM3 +
                '}';
    }

    public static class Builder {
        private double distanceKm;
        private double weightKg;
        private double volumeM3;

        public Builder distanceKm(double distanceKm) {
            this.distanceKm = distanceKm;
            return this;
        }

        public Builder weightKg(double weightKg) {
            this.weightKg = weightKg;
            return this;
        }

        public Builder volumeM3(double volumeM3) {
            this.volumeM3 = volumeM3;
            return this;
        }

        public Shipment build() {
            return new Shipment(this);
        }
    }
}
