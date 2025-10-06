package Exercicio2;
public class PaymentFactory {

    public static PaymentProcessor getPaymentProcessor(PaymentType type) {
        switch (type) {
            case CREDIT_CARD:
                return new CreditCardProcessor();
            case BOLETO:
                return new BoletoProcessor();
            case PIX:
                return new PixProcessor();
            default:
                throw new IllegalArgumentException("Tipo de pagamento não suportado: " + type);
        }
    }
}