package Exercicio3;

public class Reader implements Observer {
    private String name;

    public Reader(String name) {
        this.name = name;
    }

    @Override
    public void update(String topic, String newsTitle) {
        System.out.printf(" %s recebeu uma nova notícia em '%s': %s%n", name, topic, newsTitle);
    }

    public String getName() {
        return name;
    }
}
