package Exercicio4;

public class StatisticsDecorator extends ReportDecorator {

    public StatisticsDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        addStatistics();
    }

    private void addStatistics() {
        System.out.println(" Estatísticas de faturamento:");
        System.out.println(" - Total de pedidos: 3");
        System.out.println(" - Faturamento total: R$ 530,40");
        System.out.println(" - Ticket médio: R$ 176,80");
    }
}
