package Exercicio2;

public class PixProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.printf(" Pagamento de R$ %.2f realizado via PIX.%n", amount);
    }
}
