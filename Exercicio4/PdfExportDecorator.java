package Exercicio4;

public class PdfExportDecorator extends ReportDecorator {

    public PdfExportDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        exportToPdf();
    }

    private void exportToPdf() {
        System.out.println(" Relatório exportado em formato PDF.");
    }
}
