


public final class ShippingStrategyFactory {

    private ShippingStrategyFactory() { }

    public static ShippingStrategy of(TransportType type) {
        switch (type) {
            case TERRESTRIAL: return new TerrestrialStrategy();
            case AIR:         return new AirStrategy();
            case MARITIME:    return new MaritimeStrategy();
            default:
                throw new IllegalArgumentException("Tipo de transporte não suportado: " + type);
        }
    }
}
