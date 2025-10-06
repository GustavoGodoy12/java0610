public class Main {

    public static void main(String[] args) {

        Shipment terrestrialShipment = new Shipment.Builder()
                .distanceKm(350)
                .weightKg(180)
                .build();

        FreightCalculator calc = new FreightCalculator(
                ShippingStrategyFactory.of(TransportType.TERRESTRIAL)
        );
        double terrestrialCost = calc.calculate(terrestrialShipment);
        System.out.printf("Custo TERRESTRE: R$ %.2f (%s)%n", terrestrialCost, terrestrialShipment);

        Shipment airShipment = new Shipment.Builder()
                .weightKg(5.5)
                .build();

        calc.setStrategy(ShippingStrategyFactory.of(TransportType.AIR));
        double airCost = calc.calculate(airShipment);
        System.out.printf("Custo AÉREO: R$ %.2f (%s)%n", airCost, airShipment);


        Shipment maritimeShipment = new Shipment.Builder()
                .distanceKm(1200)
                .volumeM3(22.0)
                .build();

        calc.setStrategy(ShippingStrategyFactory.of(TransportType.MARITIME));
        double maritimeCost = calc.calculate(maritimeShipment);
        System.out.printf("Custo MARiTIMO: R$ %.2f (%s)%n", maritimeCost, maritimeShipment);
    }
}
