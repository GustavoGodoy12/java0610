package Exercicio2;
public class Main {
    public static void main(String[] args) {


        PaymentProcessor creditCard = PaymentFactory.getPaymentProcessor(PaymentType.CREDIT_CARD);
        creditCard.processPayment(250.00);

        PaymentProcessor boleto = PaymentFactory.getPaymentProcessor(PaymentType.BOLETO);
        boleto.processPayment(150.50);

        PaymentProcessor pix = PaymentFactory.getPaymentProcessor(PaymentType.PIX);
        pix.processPayment(89.99);
    }
}
