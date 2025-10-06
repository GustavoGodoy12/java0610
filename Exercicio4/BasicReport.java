package Exercicio4;
public class BasicReport implements Report {

    @Override
    public void generate() {
        System.out.println(" Relatório básico de pedidos gerado.");
        System.out.println(" - Pedido #1001: R$ 250,00");
        System.out.println(" - Pedido #1002: R$ 180,50");
        System.out.println(" - Pedido #1003: R$ 99,90");
    }
}

