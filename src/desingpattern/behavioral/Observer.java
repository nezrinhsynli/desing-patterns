package desingpattern.behavioral;

import java.util.ArrayList;
import java.util.List;

public interface Observer {
    void update(String message);
}

class Follower implements Observer {
    private String name;

    public Follower(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class Chanel {
    private List<Observer> followers = new ArrayList<>();

    public void subscribe(Observer observer) {
        followers.add(observer);
    }

    public void notifyAllObservers(String message) {
        for (Observer observer : followers) {
            observer.update(message);
        }
    }

    public static void main(String[] args) {
        Chanel chanel = new Chanel();
        chanel.subscribe(new Follower("Nezrin"));
        chanel.subscribe(new Follower("Test"));
        chanel.notifyAllObservers("Hello Followers!");
    }
}