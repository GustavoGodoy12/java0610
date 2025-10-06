package Exercicio2;

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.printf("💳 Pagamento de R$ %.2f processado via Cartão de Crédito.%n", amount);
    }
}
