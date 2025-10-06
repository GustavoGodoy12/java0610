package Exercicio5;

public class Main {

    public static void main(String[] args) {

        
        DesignDocument resumeTemplate = new DesignDocument("Currículo", "Azul e Branco", "Arial", "logo_base.png");
        DesignDocument proposalTemplate = new DesignDocument("Proposta Comercial", "Cinza e Azul", "Calibri", "logo_empresarial.png");
        DesignDocument reportTemplate = new DesignDocument("Relatório", "Preto e Branco", "Times New Roman", "logo_padrao.png");

        System.out.println("= Modelos Originais ==");
        resumeTemplate.showDetails();
        proposalTemplate.showDetails();
        reportTemplate.showDetails();

  
        DesignDocument resumeGustavo = (DesignDocument) resumeTemplate.clone();
        resumeGustavo.customize("Gustavo Godoy", "Azul e Laranja", "Roboto", "logo_gustavo.png");

        DesignDocument proposalAna = (DesignDocument) proposalTemplate.clone();
        proposalAna.customize("Ana Ribeiro", "Verde e Branco", "Helvetica", "logo_ana.png");

        DesignDocument reportJoao = (DesignDocument) reportTemplate.clone();
        reportJoao.customize("João Martins", "Roxo e Preto", "Montserrat", "logo_joao.png");

        System.out.println("\n= Documentos Personalizados =");
        resumeGustavo.showDetails();
        proposalAna.showDetails();
        reportJoao.showDetails();
    }
}