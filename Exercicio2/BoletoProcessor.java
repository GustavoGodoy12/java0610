package Exercicio2;

public class BoletoProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.printf("📄 Boleto gerado para pagamento no valor de R$ %.2f.%n", amount);
    }
}
