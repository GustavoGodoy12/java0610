package Exercicio4;

public class ChartDecorator extends ReportDecorator {

    public ChartDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        addCharts();
    }

    private void addCharts() {
        System.out.println(" Gráfico de vendas adicionado ao relatório.");
    }
}
