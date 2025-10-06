package Exercicio4;

public class Main {

    public static void main(String[] args) {

        // Relatório básico
        Report basic = new BasicReport();
        System.out.println("= Relatório Básico ==");
        basic.generate();

        // Relatório com estatísticas
        Report withStats = new StatisticsDecorator(basic);
        System.out.println("\n= Relatório com Estatísticas ==");
        withStats.generate();

        // Relatório com estatísticas e gráficos
        Report withCharts = new ChartDecorator(withStats);
        System.out.println("\n= Relatório com Estatísticas e Gráficos =");
        withCharts.generate();

        // Relatório completo com PDF
        Report fullReport = new PdfExportDecorator(withCharts);
        System.out.println("\n= Relatório Completo (PDF) =");
        fullReport.generate();
    }
}