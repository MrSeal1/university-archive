public class ConcreteObserver implements Observer{

    private String observerName;

    public ConcreteObserver(String name) {
        this.observerName = name;
    }

    @Override
    public void update(String state) {
        System.out.println(observerName + " notified, new state: " + state);
    }
}
