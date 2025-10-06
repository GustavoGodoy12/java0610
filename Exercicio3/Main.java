package Exercicio3;

public class Main {
    public static void main(String[] args) {

        // Cria os tópicos (subjects)
        Topic politica = new Topic("Política");
        Topic esportes = new Topic("Esportes");
        Topic tecnologia = new Topic("Tecnologia");

        // Cria os leitores (observers)
        Reader gustavo = new Reader("Gustavo");
        Reader ana = new Reader("Ana");
        Reader joao = new Reader("João");

        // Inscreve leitores em tópicos
        politica.subscribe(gustavo);
        politica.subscribe(ana);

        esportes.subscribe(ana);
        esportes.subscribe(joao);

        tecnologia.subscribe(gustavo);

        // Publica notícias
        politica.publishNews("Novo projeto de lei aprovado no congresso!");
        esportes.publishNews("Brasil vence a final do campeonato!");
        tecnologia.publishNews("Novo smartphone com IA é lançado no mercado!");
    }
}