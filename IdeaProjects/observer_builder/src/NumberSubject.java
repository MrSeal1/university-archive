import java.util.ArrayList;
import java.util.List;

public class NumberSubject implements Subject{

    private List<Observer> observers = new ArrayList<Observer>();
    private int number;

    private void notifyObservers() {
        for(Observer o : observers) {
            o.update(String.valueOf(number));
        }
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setState(int number) {
        this.number = number;
        notifyObservers();
    }
}
