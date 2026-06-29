public class Main {
    public static void main(String[] args) {

        ConcreteSubject subject = new ConcreteSubject();

        Observer observer1 = new ConcreteObserver("Observer1");
        Observer observer2 = new ConcreteObserver("Observer2");

        subject.addObserver(observer1);
        subject.addObserver(observer2);

        subject.setState("Hello");
        subject.removeObserver(observer2);
        subject.setState("World");


        NumberSubject numberSubject = new NumberSubject();
        Observer numberObserver = new HexaObserver();
        numberSubject.addObserver(numberObserver);

        numberSubject.setState(255);
    }
}