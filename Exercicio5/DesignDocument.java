package Exercicio5;

public class DesignDocument implements DocumentTemplate {
    private String type;        // Tipo de documento (currículo, proposta, relatório)
    private String clientName;  // Nome do cliente (personalização)
    private String colorScheme; // Esquema de cores
    private String font;        // Fonte utilizada
    private String logoPath;    // Caminho do logotipo

    public DesignDocument(String type, String colorScheme, String font, String logoPath) {
        this.type = type;
        this.colorScheme = colorScheme;
        this.font = font;
        this.logoPath = logoPath;
        this.clientName = "Padrão (não personalizado)";
    }

    @Override
    public DocumentTemplate clone() {
        try {
            return (DocumentTemplate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro ao clonar o documento: " + e.getMessage());
        }
    }

    @Override
    public void customize(String clientName, String colorScheme, String font, String logoPath) {
        this.clientName = clientName;
        if (colorScheme != null) this.colorScheme = colorScheme;
        if (font != null) this.font = font;
        if (logoPath != null) this.logoPath = logoPath;
    }

    @Override
    public void showDetails() {
        System.out.println("Tipo de Documento: " + type);
        System.out.println(" Cliente: " + clientName);
        System.out.println(" Cores: " + colorScheme);
        System.out.println(" Fonte: " + font);
        System.out.println(" Logotipo: " + logoPath);
        System.out.println("------------------------------------------");
    }
}