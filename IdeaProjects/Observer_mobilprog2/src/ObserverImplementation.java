public class ObserverImplementation implements Observer {
    // LifecycleOwner

    // ezt akarjuk megfigyelni
    private int myData = 0;

    private Subject subject;

    public ObserverImplementation(Subject subject) {
        this.subject = subject;
        this.subject.registerObserver(this);
    }

    @Override
    public void update(int data) {
        this.myData = data;
        System.out.println(myData);
    }
}
