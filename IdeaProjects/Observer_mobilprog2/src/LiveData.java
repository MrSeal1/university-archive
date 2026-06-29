import java.util.ArrayList;
import java.util.List;

public class LiveData implements Subject {
    private int dataToStore;
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        int index = observers.indexOf(observer);
        if(index >= 0) {
            observers.remove(observer);
        }

    }

    public void notifyObservers() {
        for(Observer o : observers) {
            o.update(dataToStore);
        }
    }

    public void setDataToStore(int dataToStore) {
        this.dataToStore = dataToStore;
        notifyObservers();
    }
}
