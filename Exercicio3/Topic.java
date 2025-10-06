package Exercicio3;

import java.util.List;
import java.util.ArrayList;


public class Topic implements Subject {
    private final String name;
    private final List<Observer> subscribers = new ArrayList<>();

    public Topic(String name) {
        this.name = name;
    }

    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
        System.out.printf("Inscrito no tópico '%s'%n", name);
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
        System.out.printf("Cancelou inscrição no tópico '%s'%n", name);
    }

    @Override
    public void notifyObservers(String newsTitle) {
        for (Observer o : subscribers) {
            o.update(name, newsTitle);
        }
    }

    // Publica uma notícia e notifica quem está inscrito
    public void publishNews(String title) {
        System.out.printf("Nova notícia em '%s': %s%n", name, title);
        notifyObservers(title);
    }

    public String getName() {
        return name;
    }
}
