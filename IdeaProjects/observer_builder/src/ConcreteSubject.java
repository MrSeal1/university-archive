import java.util.ArrayList;
import java.util.List;

public class ConcreteSubject implements Subject {

    // Megfigyelők listája
    private List<Observer> observers = new ArrayList<Observer>();

    // Az adat, amire kíváncsiak vagyunk
    private String state;

    private void notifyObservers() {
        for(Observer o : observers) {
            o.update(state);
        }
    }

    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }


    public String getState() {
        return state;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
}
