package Exercicio5;

public interface DocumentTemplate extends Cloneable {
    DocumentTemplate clone();
    void customize(String clientName, String colorScheme, String font, String logoPath);
    void showDetails();
}